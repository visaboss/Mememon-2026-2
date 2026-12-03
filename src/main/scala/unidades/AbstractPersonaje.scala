package cl.uchile.dcc
package unidades

import acciones.{Accion, Atacar, ConsumirPocion, EquiparArma, Moverse, Target}
import excepciones.InvalidTargetException
import utilizables.{Arma, Utilizable}

import scala.collection.mutable

/** Implementacion comun de los personajes: arma equipada, inventario, acciones y efectos de pociones.
 *
 * @param nombre  nombre de personaje
 * @param hp      puntos de vida iniciales
 * @param defensa puntos de defensa
 * @param peso    peso
 */
abstract class AbstractPersonaje(nombre: String, hp: Int, defensa: Int, peso: Double)
  extends AbstractUnidad(nombre, hp, defensa, peso), Personaje:

  var slotArma: Option[Arma] = None
  private val inventario: mutable.ListBuffer[Utilizable] = mutable.ListBuffer()

  override def equals(obj: Any): Boolean =
    if getClass == obj.getClass then
      val other = obj.asInstanceOf[Personaje]
      nombre == other.nombre &&
        hpPoints == other.hpPoints &&
        defensePoints == other.defensePoints &&
        weight == other.weight
    else false

  override def barraAccion: Double =
    if slotArma.isDefined then
      weight + 0.5 * slotArma.get.weight
    else
      weight

  override def inventarioUtilizables: List[Utilizable] = inventario.toList

  override def agregarUtilizable(objeto: Utilizable): Unit =
    inventario += objeto

  override def quitarUtilizable(objeto: Utilizable): Unit =
    inventario -= objeto

  override def desequiparArma(): Unit =
    if slotArma.isDefined then
      val arma = slotArma.get
      if !inventario.contains(arma) then inventario += arma
      slotArma = None

  override def acciones: List[Accion] =
    List(
      new Atacar("Atacar"),
      new Moverse("Moverse"),
      new EquiparArma("Equipar arma", inventarioUtilizables),
      new ConsumirPocion("Consumir pocion", inventarioUtilizables)
    )

  override protected def ejecutar(accion: Accion, objetivo: Target): Boolean =
    accion.ejecutadaPorPersonaje(this, objetivo)

  override def aumentarDefensa(cantidad: Int): Unit =
    defensePoints = defensePoints + cantidad

  override def recibirPocionMana(): Boolean =
    throw new InvalidTargetException(s"$nombre no personaje magico entonces no puede usar poción de mana")

  override def recibirFuerzaMagica(): Boolean =
    throw new InvalidTargetException(s"$nombre no personaje magico entonces no puede usar poción fuerza magica")

  override def recibirCuracion(danioMagico: Int): Boolean =
    verificarRecibe()
    curar(maxHpPoints * 20 / 100 + danioMagico / 4)
    true