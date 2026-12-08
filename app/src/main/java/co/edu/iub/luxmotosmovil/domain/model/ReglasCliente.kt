package co.edu.iub.luxmotosmovil.domain.model

import co.edu.iub.luxmotosmovil.domain.repository.ValidacionException

fun Cliente.validar() {
    if (nombre.isBlank()) throw ValidacionException("El nombre del cliente es obligatorio.")
    if (documento.isBlank()) throw ValidacionException("El documento del cliente es obligatorio.")
    if (correo.isNotBlank()) validarCorreo(correo)
}
