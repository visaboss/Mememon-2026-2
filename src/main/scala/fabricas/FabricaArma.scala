package cl.uchile.dcc
package fabricas

import unidades.Personaje
import utilizables.Arma

/** Fabrica de armas,Factory Method
 */
trait FabricaArma:

  /** Crea un arma nueva.
   *
   * @param dueno personaje al que pertenece arma
   * @return arma creada
   */
  def crear(dueno: Personaje): Arma