package cl.uchile.dcc
package fabricas

import utilizables.Fortaleza

/** Fabrica de pociones de fortaleza. */
class FabricaFortaleza extends FabricaPocion:

  /** Crea pocion de fortaleza nueva.
   *
   * @return pocion creada
   */
  override def crear(): Fortaleza =
    new Fortaleza("Fortaleza")