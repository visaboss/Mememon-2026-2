package cl.uchile.dcc
package fabricas

import unidades.Personaje
import utilizables.Espada

import scala.util.Random

/** Fabrica de espadas: crea espadas con ataque y peso en cierto rango
 *
 * @param azar generador de numeros aleatorios que define ataque y peso
 */
class FabricaEspada(azar: Random) extends FabricaAleatoria(azar), FabricaArma:

  /** Crea una espada con atributos al azar.
   *
   * @param dueno  personaje al que pertenece
   * @return espada nueva
   */
  override def crear(dueno: Personaje): Espada =
    new Espada("Espada", entre(40, 60), entre(8, 12), dueno)