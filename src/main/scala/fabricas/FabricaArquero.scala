package cl.uchile.dcc
package fabricas

import unidades.Arquero

import scala.util.Random

/** Fabrica de arqueros: crea arqueros con vida entre 80 y 110, defensa entre 6 y 12, y peso entre 30 y 45,
 * ademas de un arma y pociones al azar
 *
 * @param azar     generador de numeros aleatorios
 * @param armas     fabricas de armas disponibles para equiparlos
 * @param pociones  fabricas de pociones disponibles para su inventario
 */
class FabricaArquero(azar: Random, armas: List[FabricaArma], pociones: List[FabricaPocion])
  extends AbstractFabricaPersonaje(azar, armas, pociones):

  /** Crea arquero con atributos al azar, equipado y con su inventario.
   *
   * @param nombre nombre del personaje
   * @return  arquero creado
   */
  override def crear(nombre: String): Arquero =
    val arquero = new Arquero(nombre, entre(80, 110), entre(6, 12), entre(30, 45))
    armar(arquero)
    arquero