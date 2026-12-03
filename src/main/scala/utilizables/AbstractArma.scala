package cl.uchile.dcc
package utilizables

import acciones.AbstractTarget
import excepciones.InvalidWeaponException
import unidades.Personaje

/** Implementacion comun de armas. Por defecto ninguna clase de personaje puede equiparla,
 * cada arma sobrescribe solo las clases que si pueden usarla
 *
 * @param nombre       nombre del arma
 * @param attackPoints puntos de ataque
 * @param weight       peso
 * @param prop         dueño inicial
 */
abstract class AbstractArma(override val nombre: String, val attackPoints: Int, val weight: Double, prop: Personaje)
  extends AbstractTarget, Arma:

  private var _owner: Personaje = prop

  override def owner: Personaje = _owner

  override def equals(obj: Any): Boolean =
    if getClass == obj.getClass then
      val other = obj.asInstanceOf[Arma]
      nombre == other.nombre &&
        attackPoints == other.attackPoints &&
        weight == other.weight &&
        owner == other.owner
    else false

  override def ataqueMagico: Int = 0

  override def esMagica: Boolean = false

  override def equipablePorCaballero: Boolean = false

  override def equipablePorArquero: Boolean = false

  override def equipablePorLadron: Boolean = false

  override def equipablePorMagoNegro: Boolean = false

  override def equipablePorMagoBlanco: Boolean = false

  /** El personaje se equipa esta arma y pasa a ser su dueño
   *
   * @throws InvalidWeaponException si clase de personaje no puede usarla
   */
  override def equiparseEn(personaje: Personaje): Boolean =
    if !personaje.puedeEquipar(this) then
      throw new InvalidWeaponException(s"${personaje.nombre}, no puede equiparle por su clase")
    personaje.slotArma = Some(this)
    _owner = personaje
    true