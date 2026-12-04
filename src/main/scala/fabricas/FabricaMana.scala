package cl.uchile.dcc
package fabricas

import utilizables.Mana

/** Fabrica de pociones de mana. */
class FabricaMana extends FabricaPocion:

  /** Crea pocion de mana nueva.
   *
   * @return  pocion creada
   */
  override def crear(): Mana =
    new Mana("Mana")