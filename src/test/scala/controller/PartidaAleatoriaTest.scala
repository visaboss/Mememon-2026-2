package cl.uchile.dcc
package controller

import fabricas.{FabricaArco, FabricaArquero, FabricaBaston, FabricaCaballero, FabricaCuracion, FabricaDaga,
  FabricaEspada, FabricaFortaleza, FabricaFuerzaMagica, FabricaLadron, FabricaMagoBlanco, FabricaMagoNegro,
  FabricaMana, FabricaPersonaje, FabricaVarita}
import jugadores.Jugador

import scala.util.Random

class PartidaAleatoriaTest extends munit.FunSuite:
  var azar: Random = null
  var game: GameController = null
  var fabricas: List[FabricaPersonaje] = null

  /** Arma las fabricas de personajes con la configuracion del juego
   */
  def fabricasDelJuego(azar: Random): List[FabricaPersonaje] =
    val armas = List(new FabricaEspada(azar), new FabricaDaga(azar), new FabricaArco(azar),
      new FabricaVarita(azar), new FabricaBaston(azar))
    val armasMagicas = List(new FabricaVarita(azar), new FabricaBaston(azar))
    val pocionesComunes = List(new FabricaCuracion, new FabricaFortaleza)
    val todasLasPociones = List(new FabricaCuracion, new FabricaFortaleza, new FabricaMana, new FabricaFuerzaMagica)
    List(new FabricaCaballero(azar, armas, pocionesComunes),
      new FabricaArquero(azar, armas, pocionesComunes),
      new FabricaLadron(azar, armas, pocionesComunes),
      new FabricaMagoNegro(azar, armasMagicas, todasLasPociones),
      new FabricaMagoBlanco(azar, armasMagicas, todasLasPociones))

  override def beforeEach(context: BeforeEach): Unit =
    azar = new Random(42)
    game = new GameController(azar)
    fabricas = fabricasDelJuego(azar)

  test("controlador inicializa ambos bandos con personajes y recursos aleatorios usando fabricas"):
    val bandos = game.iniciarPartidaAleatoria(3, fabricas)
    assert(bandos.length == 2)
    assert(bandos(0).nombre == "Jugador 1")
    assert(bandos(1).nombre == "Jugador 2")
    assert(bandos(0).listaUnidades.length == 3)
    assert(bandos(1).listaUnidades.length == 3)
    assert(game.unidadesEnJuego.length == 6)

  test("todas unidades creadas son personajes vivos y con un arma equipada"):
    game.iniciarPartidaAleatoria(4, fabricas)
    for unidad <- game.unidadesEnJuego do
      assert(unidad.hpPoints > 0)
      assert(unidad.buscarAccion("Equipar arma").isDefined)
      assert(unidad.barraAccion > unidad.weight)

  test("cada unidad creada tiene un nombre distinto"):
    val unidades = game.iniciarPartidaAleatoria(4, fabricas)(0).listaUnidades
    for unidad <- unidades do
      var mismoNombre = 0
      for otra <- unidades do
        if otra.nombre == unidad.nombre then mismoNombre += 1
      assert(mismoNombre == 1)


  test("en una partida aleatoria aparecen personajes magicos y no magicos"):
    game.iniciarPartidaAleatoria(10, fabricas)
    var distintas = false
    val primera = game.unidadesEnJuego(0).acciones.length
    for unidad <- game.unidadesEnJuego do
      if unidad.acciones.length != primera then distintas = true
    assert(distintas)

  test("con una sola fabrica todos los personajes son de esa clase"):
    val soloMagosNegros = List(new FabricaMagoNegro(azar, List(new FabricaVarita(azar)), List()))
    game.iniciarPartidaAleatoria(3, soloMagosNegros)
    for unidad <- game.unidadesEnJuego do
      assert(unidad.buscarAccion("Trueno").isDefined)
      assert(unidad.buscarAccion("Meteorito").isDefined)

  test("iniciar otra partida reemplaza la anterior"):
    game.iniciarPartidaAleatoria(3, fabricas)
    game.iniciarPartidaAleatoria(2, fabricas)
    assert(game.unidadesEnJuego.length == 4)
    assert(!game.juegoTerminado)

  test("una partida aleatoria se puede jugar, unidad con turno ataca a un rival"):
    val bandos = game.iniciarPartidaAleatoria(3, fabricas)
    val actual = game.siguienteTurno().get
    var rival: Jugador = bandos(0)
    if bandos(0).listaUnidades.contains(actual) then rival = bandos(1)
    assert(game.ejecutarAccion("Atacar", rival.listaUnidades(0)))

  test("controlador es notificado cuando cae un bando aleatorio"):
    val bandos = game.iniciarPartidaAleatoria(2, fabricas)
    for unidad <- bandos(1).listaUnidades do
      unidad.recibirDanioMagico(1000)
    assert(game.juegoTerminado)
    assert(game.ultimoMensaje == Some("Fin del juego: Jugador 2 fue derrotado"))

  test("partida aleatoria necesita al menos una unidad por bando"):
    intercept[IllegalArgumentException](game.iniciarPartidaAleatoria(0, fabricas))
    assert(game.unidadesEnJuego.isEmpty)

  test("partida aleatoria necesita al menos una fabrica de personajes"):
    intercept[IllegalArgumentException](game.iniciarPartidaAleatoria(3, List()))
    assert(game.unidadesEnJuego.isEmpty)