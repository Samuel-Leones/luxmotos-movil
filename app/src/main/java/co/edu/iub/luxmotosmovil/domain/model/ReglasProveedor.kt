package co.edu.iub.luxmotosmovil.domain.model

import co.edu.iub.luxmotosmovil.domain.repository.ValidacionException

fun Proveedor.validar() {
    if (nombre.isBlank()) throw ValidacionException("El nombre del proveedor es obligatorio.")
    if (correo.isNotBlank()) validarCorreo(correo)
}
