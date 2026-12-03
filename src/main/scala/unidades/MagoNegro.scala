package cl.uchile.dcc
package unidades
import acciones.{Accion, Meteorito, Target, Trueno}
import utilizables.Arma

class MagoNegro(nombre: String,hp: Int,defensa:Int,peso: Int,mana: Int) extends AbstractPersonajeMagico(nombre, hp, defensa, peso, mana):
  override def acciones: List[Accion] =
    super.acciones ++ List(new Trueno("Trueno"), new Meteorito("Meteorito"))

  override protected def ejecutar(accion: Accion, objetivo: Target): Boolean =
    accion.ejecutadaPorMagoNegro(this, objetivo)

  override def puedeEquipar(arma: Arma): Boolean = arma.equipablePorMagoNegro