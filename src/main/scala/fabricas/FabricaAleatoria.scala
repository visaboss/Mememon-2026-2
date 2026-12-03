package cl.uchile.dcc
package fabricas

import scala.util.Random

/** Base de las fabricas que generan valores al azar
 *
 * Reune en un solo lugar la forma de elegir un numero aleatorio dentro de un
 * rango, para que ninguna fabrica tenga que repetir esa cuenta
 *
 * @param azar generador de numeros aleatorios que usa la fabrica
 */
abstract class FabricaAleatoria(azar: Random):

  /** Elige numero entero al azar entre dos limites, ambos incluidos.
   *
   * @param minimo menor valor posible
   * @param maximo mayor valor posible
   * @return un numero entre minimo y maximo
   */
  protected def entre(minimo: Int, maximo: Int): Int =
    minimo + azar.nextInt(maximo - minimo + 1)