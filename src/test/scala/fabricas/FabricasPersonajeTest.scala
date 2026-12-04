package cl.uchile.dcc
package fabricas

import unidades.{Arquero, Caballero, Ladron, MagoBlanco, MagoNegro, Personaje}
import utilizables.Fortaleza

import scala.util.Random

class FabricasPersonajeTest extends munit.FunSuite:
  var azar: Random = null
  var armas: List[FabricaArma] = null
  var armasMagicas: List[FabricaArma] = null
  var pociones: List[FabricaPocion] = null

  override def beforeEach(context: BeforeEach): Unit =
    azar = new Random(42)
    armas = List(new FabricaEspada(azar), new FabricaDaga(azar), new FabricaArco(azar),
      new FabricaVarita(azar), new FabricaBaston(azar))
    armasMagicas = List(new FabricaVarita(azar), new FabricaBaston(azar))
    pociones = List(new FabricaCuracion, new FabricaFortaleza, new FabricaMana, new FabricaFuerzaMagica)

  /** Revisa lo que toda fabrica debe entregar: un arma que su clase puede usar y de 0 a 3 pociones */
  def revisarRecursos(personaje: Personaje): Unit =
    assert(personaje.slotArma.isDefined)
    assert(personaje.puedeEquipar(personaje.slotArma.get))
    assert(personaje.slotArma.get.owner == personaje)
    assert(personaje.inventarioUtilizables.length <= 3)

  test("fabrica de caballeros crea caballeros con atributos en su rango y sus recursos"):
    val fabrica = new FabricaCaballero(azar, armas, pociones)
    for i <- 1 to 30 do
      val caballero: Caballero = fabrica.crear("Arthur")
      assert(caballero.nombre == "Arthur")
      assert(caballero.hpPoints >= 100 && caballero.hpPoints <= 140)
      assert(caballero.defensePoints >= 10 && caballero.defensePoints <= 20)
      assert(caballero.weight >= 60 && caballero.weight <= 80)
      revisarRecursos(caballero)

  test("fabrica de arqueros crea arqueros con atributos en su rango y sus recursos"):
    val fabrica = new FabricaArquero(azar, armas, pociones)
    for i <- 1 to 30 do
      val arquero: Arquero = fabrica.crear("Robin")
      assert(arquero.hpPoints >= 80 && arquero.hpPoints <= 110)
      assert(arquero.defensePoints >= 6 && arquero.defensePoints <= 12)
      assert(arquero.weight >= 30 && arquero.weight <= 45)
      revisarRecursos(arquero)

  test(" fabrica de ladrones crea ladrones con atributos en su rango y sus recursos"):
    val fabrica = new FabricaLadron(azar, armas, pociones)
    for i <- 1 to 30 do
      val ladron: Ladron = fabrica.crear("Zidane")
      assert(ladron.hpPoints >= 70 && ladron.hpPoints <= 100)
      assert(ladron.defensePoints >= 4 && ladron.defensePoints <= 10)
      assert(ladron.weight >= 20 && ladron.weight <= 35)
      revisarRecursos(ladron)

  test(" fabrica de magos negros crea magos con mana en su rango y un arma magica"):
    val fabrica = new FabricaMagoNegro(azar, armasMagicas, pociones)
    for i <- 1 to 30 do
      val mago: MagoNegro = fabrica.crear("Vivi")
      assert(mago.hpPoints >= 60 && mago.hpPoints <= 90)
      assert(mago.defensePoints >= 3 && mago.defensePoints <= 8)
      assert(mago.weight >= 35 && mago.weight <= 50)
      assert(mago.manaPoints >= 60 && mago.manaPoints <= 100)
      assert(mago.slotArma.get.esMagica)
      revisarRecursos(mago)

  test("fabrica de magos blancos crea magos con mana en su rango y un arma magica"):
    val fabrica = new FabricaMagoBlanco(azar, armasMagicas, pociones)
    for i <- 1 to 30 do
      val mago: MagoBlanco = fabrica.crear("Rosa")
      assert(mago.hpPoints >= 60 && mago.hpPoints <= 90)
      assert(mago.defensePoints >= 3 && mago.defensePoints <= 8)
      assert(mago.weight >= 35 && mago.weight <= 50)
      assert(mago.manaPoints >= 60 && mago.manaPoints <= 100)
      assert(mago.slotArma.get.esMagica)
      revisarRecursos(mago)

  test("fabrica de personajes solo usa las fabricas de pociones que recibe"):
    val fabrica = new FabricaCaballero(azar, armas, List(new FabricaFortaleza))
    for i <- 1 to 30 do
      val caballero = fabrica.crear("Arthur")
      for objeto <- caballero.inventarioUtilizables do
        assertEquals(objeto, new Fortaleza("Fortaleza"))

  test("sin fabricas de pociones el personaje queda con el inventario vacio"):
    val caballero = new FabricaCaballero(azar, armas, List()).crear("Arthur")
    assert(caballero.inventarioUtilizables.isEmpty)

  test("si ninguna arma le sirve a su clase, el personaje queda sin arma"):
    val caballero = new FabricaCaballero(azar, List(new FabricaBaston(azar)), pociones).crear("Arthur")
    assert(caballero.slotArma.isEmpty)

  test(" fabrica de personajes no entrega siempre los mismos valores"):
    val fabrica = new FabricaCaballero(azar, armas, pociones)
    val primero = fabrica.crear("Arthur").hpPoints
    var distinto = false
    for i <- 1 to 30 do
      if fabrica.crear("Arthur").hpPoints != primero then distinto = true
    assert(distinto)

  test("en varias creaciones aparecen personajes con y sin pociones"):
    val fabrica = new FabricaCaballero(azar, armas, pociones)
    var conPociones = false
    var sinPociones = false
    for i <- 1 to 30 do
      if fabrica.crear("Arthur").inventarioUtilizables.isEmpty then sinPociones = true
      else conPociones = true
    assert(conPociones)
    assert(sinPociones)

 