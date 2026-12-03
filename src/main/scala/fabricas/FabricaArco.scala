package cl.uchile.dcc
package fabricas

import unidades.Personaje
import utilizables.Arco

import scala.util.Random

/** Fabrica de arcos: crea arcos con ataque Y peso en cierto rango
 *
 * @param azar  generador de numeros aleatorios que define  ataque y peso
 */
class FabricaArco(azar: Random) extends FabricaAleatoria(azar), FabricaArma:

  /** Crea  arco con atributos al azar.
   *
   * @param dueno  personaje al que pertenece
   * @return arco nuevo
   */
  override def crear(dueno: Personaje): Arco =
    new Arco("Arco", entre(30, 45), entre(5, 8), dueno)