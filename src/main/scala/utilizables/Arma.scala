package cl.uchile.dcc
package utilizables

import unidades.Personaje

/** Contrato de arma: utilizable con ataque, peso y dueño, que solo ciertas clases de personaje pueden equipar
 *
 * Las demas clases usan este trait como tipo, en vez de la clase abstracta [[AbstractArma]]
 */
trait Arma extends Utilizable:

  /** puntos de ataque de arma */
  val attackPoints: Int

  /** peso del arma */
  val weight: Double

  /** personaje al que pertenece el arma. */
  def owner: Personaje

  /** ataque magico de arma
   *
   * @return ataque magico, o 0 si arma no magica
   */
  def ataqueMagico: Int

  /** Indica si arma es magica
   *
   * @return true si sirve para lanzar hechizos
   */
  def esMagica: Boolean

  /** @return true si un caballero puede equiparla */
  def equipablePorCaballero: Boolean

  /** @return `true` si un arquero puede equiparla */
  def equipablePorArquero: Boolean

  /** @return `true` si un ladron puede equiparla */
  def equipablePorLadron: Boolean

  /** @return `true` si un mago negro puede equiparla */
  def equipablePorMagoNegro: Boolean

  /** @return `true` si un mago blanco puede equiparla */
  def equipablePorMagoBlanco: Boolean