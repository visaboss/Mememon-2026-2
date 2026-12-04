package cl.uchile.dcc
package unidades

/** Contrato de un personaje magico, personaje con mana capaz de lanzar hechizos */
trait PersonajeMagico extends Personaje:

  /** puntos de mana actuales */
  var manaPoints: Double

  /** Indica si esta activo efecto de pocion de fuerza magica
   */
  def tieneFuerzaMagica: Boolean

  /** Indica si tiene equipada arma magica, necesaria para lanzar hechizos
   */
  def tieneArmaMagica: Boolean

  /** daño magico que hace con arma, aumentado si tiene fuerza magica.
   *
   * @return daño magico actual
   */
  def danioMagico: Int

  /** Descuenta mana de hechizo lanzado
   *
   * @param costo mana que cuesta el hechizo
   */
  def pagarHechizo(costo: Int): Unit