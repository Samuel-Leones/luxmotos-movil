package co.edu.iub.luxmotosmovil.ui.proveedores.lista

import co.edu.iub.luxmotosmovil.domain.model.Proveedor

data class ProveedoresUiState(
    val cargando: Boolean = true,
    val proveedores: List<Proveedor> = emptyList(),
    val error: String? = null,
    val esAdmin: Boolean = false,
    val porEliminar: Proveedor? = null,
    val mensaje: String? = null
)
