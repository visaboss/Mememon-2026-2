package cl.uchile.dcc
package fabricas

import unidades.Personaje
import utilizables.Baston

import scala.util.Random

/** Fabrica de bastones: crea bastones con ataque y peso en cierto rango
 *
 * @param azar generador de numeros aleatorios que define ataque, peso y ataque magico
 */
class FabricaBaston(azar: Random) extends FabricaAleatoria(azar), FabricaArma:

  /** Crea  baston con atributos al azar.
   *
   * @param dueno  personaje al que pertenece
   * @return baston nuevo
   */
  override def crear(dueno: Personaje): Baston =
    new Baston("Baston", entre(15, 25), entre(6, 10), dueno, entre(40, 60))