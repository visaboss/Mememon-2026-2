package cl.uchile.dcc
package fabricas

import unidades.Personaje

/** Fabrica de personajes (patron Factory Method):
 *
 * Cliente: el [[controller.GameController]], que recibe una lista de estas fabricas en
 * iniciarPartidaAleatoria y las usa para armar los bandos.
 */
trait FabricaPersonaje:

  /** Crea personaje nuevo
   *
   * @param nombre nombre de personaje
   * @return  personaje creado
   */
  def crear(nombre: String): Personaje