package cl.uchile.dcc
package fabricas

import utilizables.Pocion

/** Fabrica de pociones patron Factory Method
 */
trait FabricaPocion:

  /** Crea  pocion nueva.
   *
   * @return pocion creada
   */
  def crear(): Pocion