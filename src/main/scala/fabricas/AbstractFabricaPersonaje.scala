package cl.uchile.dcc
package fabricas

import unidades.Personaje
import utilizables.Arma

import scala.collection.mutable
import scala.util.Random

/** Comportamiento comun de fabricas de personajes, dar a cada personaje arma y pociones al azar.
 *
 * @param azar     generador de numeros aleatorios
 * @param armas    fabricas de armas que puede usar para equipar al personaje
 * @param pociones fabricas de pociones que puede usar para llenar su inventario
 */
abstract class AbstractFabricaPersonaje(azar: Random, armas: List[FabricaArma], pociones: List[FabricaPocion])
  extends FabricaAleatoria(azar), FabricaPersonaje:

  private val maxPociones: Int = 3

  /** Entrega al personaje sus recursos
   *
   * @param personaje  personaje recien creado
   */
  protected def armar(personaje: Personaje): Unit =
    equiparArmaAleatoria(personaje)
    agregarPocionesAleatorias(personaje)

  /** Crea un arma con cada fabrica
   */
  private def equiparArmaAleatoria(personaje: Personaje): Unit =
    val permitidas = mutable.ListBuffer[Arma]()
    for fabrica <- armas do
      val arma = fabrica.crear(personaje)
      if personaje.puedeEquipar(arma) then permitidas += arma
    if permitidas.nonEmpty then
      permitidas(entre(0, permitidas.length - 1)).equiparseEn(personaje)

  /** Agrega al inventario del personaje entre 0 y 3 pociones, cada una de una fabrica elegida al azar*/
  private def agregarPocionesAleatorias(personaje: Personaje): Unit =
    if pociones.nonEmpty then
      val cantidad = entre(0, maxPociones)
      for i <- 1 to cantidad do
        val fabrica = pociones(entre(0, pociones.length - 1))
        personaje.agregarUtilizable(fabrica.crear())