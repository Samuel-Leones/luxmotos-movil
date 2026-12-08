package co.edu.iub.luxmotosmovil.domain.model

data class Producto(
    val id: Int = 0,
    val codigo: String,
    val nombre: String,
    val descripcion: String = "",
    val precio: Double,
    val stockActual: Int = 0,
    val stockMinimo: Int = 0,
    val categoriaId: Int? = null,
    val categoria: String = "",
    val proveedorId: Int? = null,
    val proveedor: String = ""
) {
    // Regla de negocio: agotado si no hay unidades; stock bajo si llegó al mínimo.
    val estadoStock: EstadoStock
        get() = when {
            stockActual <= 0 -> EstadoStock.AGOTADO
            stockActual <= stockMinimo -> EstadoStock.BAJO
            else -> EstadoStock.DISPONIBLE
        }
}
