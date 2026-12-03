package cl.uchile.dcc
package unidades

/** Implementacion comun de los personajes magicos
 *
 * @param nombre     nombre del personaje
 * @param hp         puntos de vida iniciales
 * @param defensa    puntos de defensa
 * @param peso       peso
 * @param manaPoints puntos de mana iniciales
 */
abstract class AbstractPersonajeMagico(nombre: String, hp: Int, defensa: Int, peso: Double, var manaPoints: Double)
  extends AbstractPersonaje(nombre, hp, defensa, peso), PersonajeMagico:

  /** Mana maximo,  mana con el que se creo el personaje */
  val maxManaPoints: Double = manaPoints
  private var fuerzaMagicaActiva: Boolean = false

  override def equals(obj: Any): Boolean =
    super.equals(obj) &&
      manaPoints == obj.asInstanceOf[PersonajeMagico].manaPoints

  override def tieneFuerzaMagica: Boolean = fuerzaMagicaActiva

  override def tieneArmaMagica: Boolean = slotArma.isDefined && slotArma.get.esMagica

  override def danioMagico: Int =
    val base = if slotArma.isDefined then slotArma.get.ataqueMagico else 0
    if fuerzaMagicaActiva then base * 3 / 2 else base

  override def pagarHechizo(costo: Int): Unit =
    manaPoints = manaPoints - costo
    fuerzaMagicaActiva = false

  override def recibirPocionMana(): Boolean =
    manaPoints = manaPoints + maxManaPoints * 0.3
    if manaPoints > maxManaPoints then manaPoints = maxManaPoints
    true

  override def recibirFuerzaMagica(): Boolean =
    fuerzaMagicaActiva = true
    true