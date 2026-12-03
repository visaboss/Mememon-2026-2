package cl.uchile.dcc
package unidades

import acciones.Atacar
import excepciones.MissingWeaponException
import utilizables.Espada

class DesequiparArmaTest extends munit.FunSuite:
  var caballero: Caballero = null
  var espada: Espada = null
  var enemigo: Enemigo = null

  override def beforeEach(context: BeforeEach): Unit =
    caballero = new Caballero("Arthur", 100, 15, 70)
    espada = new Espada("Excalibur", 50, 6, caballero)
    enemigo = new Enemigo("Goblin", 100, 10, 30, 20)

  test("desequipar deja a personaje sin arma y arma en su inventario"):
    espada.equiparseEn(caballero)
    caballero.desequiparArma()
    assert(caballero.slotArma.isEmpty)
    assert(caballero.inventarioUtilizables.contains(espada))

  test(" arma equipada de inventario no se duplica al desequiparla"):
    caballero.agregarUtilizable(espada)
    caballero.doAction(caballero.buscarAccion("Equipar arma").get, espada)
    caballero.desequiparArma()
    assert(caballero.inventarioUtilizables.length == 1)

  test("al desequipar, barra de accion vuelve a ser solo su peso"):
    espada.equiparseEn(caballero)
    assert(caballero.barraAccion == 73.0)
    caballero.desequiparArma()
    assert(caballero.barraAccion == 70.0)

  test("despues de desequipar no puede atacar"):
    espada.equiparseEn(caballero)
    caballero.desequiparArma()
    intercept[MissingWeaponException](caballero.doAction(new Atacar("Atacar"), enemigo))
    assert(enemigo.hpPoints == 100)

  test("despues de desequipar puede volver a equipar el arma desde su inventario"):
    espada.equiparseEn(caballero)
    caballero.desequiparArma()
    assert(caballero.doAction(caballero.buscarAccion("Equipar arma").get, espada))
    assert(caballero.slotArma == Some(espada))

  test("el arma desequipada conserva a su dueño"):
    espada.equiparseEn(caballero)
    caballero.desequiparArma()
    assert(espada.owner == caballero)

  test("desequipar sin arma no cambia nada"):
    caballero.desequiparArma()
    assert(caballero.slotArma.isEmpty)
    assert(caballero.inventarioUtilizables.isEmpty)