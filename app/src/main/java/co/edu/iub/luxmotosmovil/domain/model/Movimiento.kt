package co.edu.iub.luxmotosmovil.domain.model

data class Movimiento(
    val id: Int,
    val fecha: String,
    val tipo: String,
    val cantidad: Int,
    val stockResultante: Int,
    val motivo: String,
    val usuario: String
)

data class NuevoMovimiento(
    val productoId: Int,
    val tipo: TipoMovimiento,
    val cantidad: Int,
    val motivo: String
)
