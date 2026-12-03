package cl.uchile.dcc
package fabricas

import unidades.MagoNegro

import scala.util.Random

/** Fabrica de magos negros,crea magos negros con vida entre 60 y 90, defensa entre 3 y 8, peso entre 35 y 50
 * y mana entre 60 y 100, ademas de un arma y pociones al azar.
 *
 * @param azar     generador de numeros aleatorios
 * @param armas    fabricas de armas disponibles para equiparlos
 * @param pociones  fabricas de pociones disponibles para su inventario
 */
class FabricaMagoNegro(azar: Random, armas: List[FabricaArma], pociones: List[FabricaPocion])
  extends AbstractFabricaPersonaje(azar, armas, pociones):

  /** Crea mago negro con atributos al azar, equipado y con su inventario.
   *
   * @param nombre nombre del personaje
   * @return mago negro creado
   */
  override def crear(nombre: String): MagoNegro =
    val magoNegro = new MagoNegro(nombre, entre(60, 90), entre(3, 8), entre(35, 50), entre(60, 100))
    armar(magoNegro)
    magoNegro