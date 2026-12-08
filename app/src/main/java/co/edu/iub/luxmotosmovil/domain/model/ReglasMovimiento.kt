package co.edu.iub.luxmotosmovil.domain.model

import co.edu.iub.luxmotosmovil.domain.repository.ValidacionException

fun NuevoMovimiento.validar(stockActual: Int) {
    if (cantidad <= 0) throw ValidacionException("La cantidad debe ser mayor que cero.")
    if (tipo == TipoMovimiento.SALIDA && cantidad > stockActual) {
        throw ValidacionException("No hay stock suficiente: solo quedan $stockActual unidades.")
    }
    if (motivo.isBlank()) throw ValidacionException("Escribe el motivo del movimiento.")
}
