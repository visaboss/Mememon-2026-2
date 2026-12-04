package cl.uchile.dcc
package observer

import unidades.Unidad

/** Observador de prueba: cuenta cuantas unidades derrotadas le avisan. */
class ObservadorDeUnidades extends Observer[Unidad]:
  var notificaciones: Int = 0
  var ultima: Option[Unidad] = None

  override def update(subject: Subject[Unidad], response: Unidad): Unit =
    notificaciones += 1
    ultima = Some(response)