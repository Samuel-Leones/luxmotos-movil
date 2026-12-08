package co.edu.iub.luxmotosmovil.domain.model

import co.edu.iub.luxmotosmovil.domain.repository.ValidacionException

fun Producto.validar() {
    if (codigo.isBlank()) throw ValidacionException("El código del producto es obligatorio.")
    if (nombre.isBlank()) throw ValidacionException("El nombre del producto es obligatorio.")
    if (precio <= 0) throw ValidacionException("El precio debe ser mayor que cero.")
    if (stockActual < 0) throw ValidacionException("El stock no puede ser negativo.")
    if (stockMinimo < 0) throw ValidacionException("El stock mínimo no puede ser negativo.")
    if (categoriaId == null) throw ValidacionException("Selecciona una categoría.")
}
