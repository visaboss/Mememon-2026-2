package cl.uchile.dcc
package fabricas

import utilizables.FuerzaMagica

/** Fabrica de pociones de fuerza magica. */
class FabricaFuerzaMagica extends FabricaPocion:

  /** Crea pocion de fuerza magica nueva.
   *
   * @return pocion creada
   */
  override def crear(): FuerzaMagica =
    new FuerzaMagica("Fuerza Magica")