package cl.uchile.dcc
package unidades

import utilizables.{Arma, Utilizable}

/** Contrato personaje
 */
trait Personaje extends Unidad:

  /** arma equipada, o None si no tiene 
   * */
  var slotArma: Option[Arma]

  /** utilizables que personaje lleva en inventario.
   * @return copia del inventario
   */
  
  def inventarioUtilizables: List[Utilizable]

  /** Agrega utilizable a inventario.
   *
   * @param objeto utilizable que se agrega
   */
  def agregarUtilizable(objeto: Utilizable): Unit

  /** Saca utilizable de inventario
   *
   * @param objeto utilizable que se saca
   */
  def quitarUtilizable(objeto: Utilizable): Unit


  def desequiparArma(): Unit

  /** Indica si clase de personaje puede usar un arma
   *
   * @param arma arma a revisar
   * @return true si su clase puede equiparla
   */
  def puedeEquipar(arma: Arma): Boolean

  /** Aumenta defensa de personaje.
   *
   * @param cantidad puntos de defensa que gana
   */
  def aumentarDefensa(cantidad: Int): Unit

  /** Efecto pocion de mana sobre personaje
   * 
   * @return true si personaje puede recibirla
   * @throws excepciones.InvalidTargetException si el personaje no es magico
   */
  def recibirPocionMana(): Boolean

  /** Efecto de la pocion de fuerza magica sobre el personaje.
   *
   * @return true si personaje puede recibirla
   * @throws excepciones.InvalidTargetException si el personaje no es magico
   */
  def recibirFuerzaMagica(): Boolean