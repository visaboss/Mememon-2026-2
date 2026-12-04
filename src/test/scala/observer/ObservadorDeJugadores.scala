package cl.uchile.dcc
package observer

import jugadores.Player

/** Observador de prueba: cuenta cuantos jugadores derrotados le avisan. */
class ObservadorDeJugadores extends Observer[Player]:
  var notificaciones: Int = 0
  var ultimo: Option[Player] = None

  override def update(subject: Subject[Player], response: Player): Unit =
    notificaciones += 1
    ultimo = Some(response)