package co.edu.iub.luxmotosmovil.ui.inventario.movimiento

import co.edu.iub.luxmotosmovil.domain.model.Producto
import co.edu.iub.luxmotosmovil.domain.model.TipoMovimiento

data class MovimientoUiState(
    val cargando: Boolean = true,
    val guardando: Boolean = false,
    val producto: Producto? = null,
    val tipo: TipoMovimiento = TipoMovimiento.ENTRADA,
    val cantidad: String = "",
    val motivo: String = "",
    val error: String? = null,
    val registrado: Boolean = false
)
