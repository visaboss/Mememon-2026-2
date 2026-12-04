package cl.uchile.dcc
package unidades

import acciones.{Source, Target}
import mapajuego.Panel

import observer.Subject
//T esta tiene el mismo-ish nombre que el nombre de carpeta, por lo que de aqui sale
//T todo el resto,
//T dealmente como de aqui va a salir todo lo demas, es muy,general para ser ocupado  entonces tiene que ser trait
//mas adelante, en otros files dentro de esta misma carpeta, cuando nos empecemos a ir mas por las ramas,
//y bajesmos de clases abstractas, podemos empezar a implementar clases


//notar que no es necesario que argumento de package igual a el del file pero es convencion


/** Contrato de toda unidad, personajes y enemigos
 *
 * Notar que una unidad que hace accion es Source, y la que recibe es Target
 * y avisa a observadores cuando es derrotada
 * */

trait Unidad extends Source, Target, Subject[Unidad]:
  val nombre:String
  var hpPoints: Int
  var defensePoints: Int
  var weight:Double
  var panelActual: Option[Panel]

/**
 * maximod de barra de accion de unidad
 * */
  def barraAccion : Double

  /**
   * @return true si puntos de vida no positivos
   * */
  def estaDerrotada: Boolean


/** Recibe daño magico, sin restar a defensa
 * @param danio puntos de vida que pierde
 * */
  def recibirDanioMagico(danio: Int): Unit



/**
 * Puntos de vida maximos, vida con que se crea la unidad
 * */
  def maxHpPoints: Int


/** Recupera puntos de vida, con restriccion de que no sea mas que la maxima
 *
 * @param cantidad puntos de vida que se recupera
 *
 * */
  def curar(cantidad: Int): Unit
