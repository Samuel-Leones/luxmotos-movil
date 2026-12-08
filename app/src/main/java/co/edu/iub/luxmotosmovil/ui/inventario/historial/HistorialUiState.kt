package co.edu.iub.luxmotosmovil.ui.inventario.historial

import co.edu.iub.luxmotosmovil.domain.model.Movimiento
import co.edu.iub.luxmotosmovil.domain.model.Producto

data class HistorialUiState(
    val cargando: Boolean = true,
    val producto: Producto? = null,
    val movimientos: List<Movimiento> = emptyList(),
    val error: String? = null
)
