package cl.uchile.dcc
package utilizables
import unidades.Personaje


abstract class ArmaMagic(nombre: String, ataque: Int,
                         peso: Double, prop: Personaje, val attackPointsM: Int) extends AbstractArma(nombre, ataque, peso, prop):
  override def equals(obj: Any): Boolean =
    super.equals(obj) &&
      attackPointsM == obj.asInstanceOf[ArmaMagic].attackPointsM

  override def ataqueMagico: Int = attackPointsM

  /**
   * @return valor de verdad sobre si es magica, lo cual lo es
   * */
  override def esMagica: Boolean = true
  