package cl.uchile.dcc
package fabricas

import utilizables.Curacion

/** Fabrica de pociones de curacion. */
class FabricaCuracion extends FabricaPocion:

  /** Crea pocion de curacion nueva.
   *
   * @return  pocion creada
   */
  override def crear(): Curacion =
    new Curacion("Curacion")