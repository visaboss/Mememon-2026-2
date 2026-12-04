package cl.uchile.dcc
package fabricas

import unidades.Personaje
import utilizables.Varita

import scala.util.Random

/** Fabrica de varitas: crea varitas con ataque y pes en cierto rango
 *
 * @param azar generador de numeros aleatorios que define ataque,peso, ataque magico
 */
class FabricaVarita(azar: Random) extends FabricaAleatoria(azar), FabricaArma:

  /** Crea varita con atributos al azar.
   *
   * @param dueno personaje al que pertenece
   * @return  varita nueva
   */
  override def crear(dueno: Personaje): Varita =
    new Varita("Varita", entre(10, 20), entre(2, 4), dueno, entre(30, 50))