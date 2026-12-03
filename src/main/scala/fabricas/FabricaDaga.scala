package cl.uchile.dcc
package fabricas

import unidades.Personaje
import utilizables.Daga

import scala.util.Random

/** Fabrica de dagas: crea dagas con ataque y peso en cierto rango
 *
 * @param azar generador de numeros aleatorios que define ataque y peso
 */
class FabricaDaga(azar: Random) extends FabricaAleatoria(azar), FabricaArma:

  /** Crea daga con atributos al azar.
   *
   * @param dueno personaje al que pertenece
   * @return  daga nueva
   */
  override def crear(dueno: Personaje): Daga =
    new Daga("Daga", entre(20, 35), entre(3, 6), dueno)