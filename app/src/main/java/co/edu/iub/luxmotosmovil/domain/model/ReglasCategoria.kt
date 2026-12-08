package co.edu.iub.luxmotosmovil.domain.model

import co.edu.iub.luxmotosmovil.domain.repository.ValidacionException

fun Categoria.validar() {
    if (nombre.isBlank()) throw ValidacionException("El nombre de la categoría es obligatorio.")
}
