package co.edu.iub.luxmotosmovil.ui.productos.detalle

import co.edu.iub.luxmotosmovil.domain.model.Producto

data class ProductoDetalleUiState(
    val cargando: Boolean = true,
    val producto: Producto? = null,
    val error: String? = null,
    val esAdmin: Boolean = false,
    val confirmandoEliminar: Boolean = false,
    val mensaje: String? = null,
    val eliminado: Boolean = false
)
