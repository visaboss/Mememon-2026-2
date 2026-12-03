package cl.uchile.dcc
package fabricas

import unidades.Caballero

import scala.util.Random

/** Fabrica de caballeros: crea caballeros con vida entre 100 y 140, defensa entre 10 y 20, y peso entre 60 y 80,
 * ademas de un arma y pociones al azar.
 *
 * @param azar     generador de numeros aleatorios
 * @param armas    fabricas de armas disponibles para equiparlos
 * @param pociones fabricas de pociones disponibles para su inventario
 */
class FabricaCaballero(azar: Random, armas: List[FabricaArma], pociones: List[FabricaPocion])
  extends AbstractFabricaPersonaje(azar, armas, pociones):

  /** Crea caballero con atributos al azar, equipado y con su inventario.
   *
   * @param nombre nombre del personaje
   * @return caballero creado
   */
  override def crear(nombre: String): Caballero =
    val caballero = new Caballero(nombre, entre(100, 140), entre(10, 20), entre(60, 80))
    armar(caballero)
    caballero