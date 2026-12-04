package cl.uchile.dcc
package fabricas

import unidades.MagoBlanco

import scala.util.Random

/** Fabrica magos blancos, crea magos blancos con vida entre 60 y 90, defensa entre 3 y 8, peso entre 35 y 50
 * y mana entre 60 y 100, ademas de un arma y pociones al azar.
 *
 * @param azar     generador de numeros aleatorios
 * @param armas     fabricas de armas disponibles para equiparlos
 * @param pociones fabricas de pociones disponibles para su inventario
 */
class FabricaMagoBlanco(azar: Random, armas: List[FabricaArma], pociones: List[FabricaPocion])
  extends AbstractFabricaPersonaje(azar, armas, pociones):

  /** Crea mago blanco con atributos al azar, equipado y con inventario.
   *
   * @param nombre  nombre del personaje
   * @return mago blanco creado
   */
  override def crear(nombre: String): MagoBlanco =
    val magoBlanco = new MagoBlanco(nombre, entre(60, 90), entre(3, 8), entre(35, 50), entre(60, 100))
    armar(magoBlanco)
    magoBlanco