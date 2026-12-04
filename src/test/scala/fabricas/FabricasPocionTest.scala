package cl.uchile.dcc
package fabricas

import utilizables.{Curacion, Fortaleza, FuerzaMagica, Mana}

class FabricasPocionTest extends munit.FunSuite:

  test("fabrica de curacion crea pociones de curacion"):
    val pocion: Curacion = new FabricaCuracion().crear()
    assertEquals(pocion, new Curacion("Curacion"))

  test("fabrica de fortaleza crea pociones de fortaleza"):
    val pocion: Fortaleza = new FabricaFortaleza().crear()
    assertEquals(pocion, new Fortaleza("Fortaleza"))

  test("fabrica de mana crea pociones de mana"):
    val pocion: Mana = new FabricaMana().crear()
    assertEquals(pocion, new Mana("Mana"))

  test("fabrica de fuerza magica crea pociones de fuerza magica"):
    val pocion: FuerzaMagica = new FabricaFuerzaMagica().crear()
    assertEquals(pocion, new FuerzaMagica("Fuerza Magica"))