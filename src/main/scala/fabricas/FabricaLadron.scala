package cl.uchile.dcc
package fabricas

import unidades.Ladron

import scala.util.Random

/** Fabrica de ladrones, crea ladrones con vida entre 70 y 100, defensa entre 4 y 10, y peso entre 20 y 35,
 * ademas de un arma y pociones al azar.
 *
 * @param azar  generador de numeros aleatorios
 * @param armas   fabricas de armas disponibles para equiparlos
 * @param pociones  fabricas de pociones disponibles para su inventario
 */
class FabricaLadron(azar: Random, armas: List[FabricaArma], pociones: List[FabricaPocion])
  extends AbstractFabricaPersonaje(azar, armas, pociones):

  /** Crea ladron con atributos al azar, equipado y con su inventario.
   *
   * @param nombre nombre del personaje
   * @return ladron creado
   */
  override def crear(nombre: String): Ladron =
    val ladron = new Ladron(nombre, entre(70, 100), entre(4, 10), entre(20, 35))
    armar(ladron)
    ladron