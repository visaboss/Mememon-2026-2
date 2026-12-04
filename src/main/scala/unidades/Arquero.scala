package cl.uchile.dcc
package unidades
import utilizables.Arma
class Arquero(nombre: String,hp: Int,defensa: Int,peso: Int) extends AbstractPersonaje(nombre, hp, defensa, peso):
  override def puedeEquipar(arma: Arma): Boolean = arma.equipablePorArquero
  