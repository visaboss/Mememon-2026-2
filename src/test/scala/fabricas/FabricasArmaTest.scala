package cl.uchile.dcc
package fabricas

import unidades.Caballero
import utilizables.{Arco, Baston, Daga, Espada, Varita}

import scala.util.Random

class FabricasArmaTest extends munit.FunSuite:
  var azar: Random = null
  var dueno: Caballero = null

  override def beforeEach(context: BeforeEach): Unit =
    azar = new Random(42)
    dueno = new Caballero("Arthur", 100, 15, 70)

  test("fabrica de espadas crea espadas dedueño con ataque y peso en su rango"):
    val fabrica = new FabricaEspada(azar)
    for i <- 1 to 50 do
      val espada: Espada = fabrica.crear(dueno)
      assert(espada.nombre == "Espada")
      assert(espada.owner == dueno)
      assert(espada.attackPoints >= 40 && espada.attackPoints <= 60)
      assert(espada.weight >= 8 && espada.weight <= 12)

  test("fabrica de dagas crea dagas de dueño con ataque y peso en rango"):
    val fabrica = new FabricaDaga(azar)
    for i <- 1 to 50 do
      val daga: Daga = fabrica.crear(dueno)
      assert(daga.nombre == "Daga")
      assert(daga.owner == dueno)
      assert(daga.attackPoints >= 20 && daga.attackPoints <= 35)
      assert(daga.weight >= 3 && daga.weight <= 6)

  test("fabrica de arcos crea arcos de dueño con ataque y peso en rango"):
    val fabrica = new FabricaArco(azar)
    for i <- 1 to 50 do
      val arco: Arco = fabrica.crear(dueno)
      assert(arco.nombre == "Arco")
      assert(arco.owner == dueno)
      assert(arco.attackPoints >= 30 && arco.attackPoints <= 45)
      assert(arco.weight >= 5 && arco.weight <= 8)

  test("fabrica de varitas crea varitas magicas con ataque, peso y ataque magico en rango"):
    val fabrica = new FabricaVarita(azar)
    for i <- 1 to 50 do
      val varita: Varita = fabrica.crear(dueno)
      assert(varita.nombre == "Varita")
      assert(varita.owner == dueno)
      assert(varita.esMagica)
      assert(varita.attackPoints >= 10 && varita.attackPoints <= 20)
      assert(varita.weight >= 2 && varita.weight <= 4)
      assert(varita.ataqueMagico >= 30 && varita.ataqueMagico <= 50)

  test("fabrica de bastones crea bastones magicos con ataque, peso y ataque magico en rango"):
    val fabrica = new FabricaBaston(azar)
    for i <- 1 to 50 do
      val baston: Baston = fabrica.crear(dueno)
      assert(baston.nombre == "Baston")
      assert(baston.owner == dueno)
      assert(baston.esMagica)
      assert(baston.attackPoints >= 15 && baston.attackPoints <= 25)
      assert(baston.weight >= 6 && baston.weight <= 10)
      assert(baston.ataqueMagico >= 40 && baston.ataqueMagico <= 60)

  test("fabrica de armas no entrega siempre los mismos valores"):
    val fabrica = new FabricaEspada(azar)
    val primera = fabrica.crear(dueno).attackPoints
    var distinto = false
    for i <- 1 to 30 do
      if fabrica.crear(dueno).attackPoints != primera then distinto = true
    assert(distinto)

