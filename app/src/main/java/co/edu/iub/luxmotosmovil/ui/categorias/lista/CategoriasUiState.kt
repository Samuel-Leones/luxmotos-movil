package co.edu.iub.luxmotosmovil.ui.categorias.lista

import co.edu.iub.luxmotosmovil.domain.model.Categoria

data class CategoriasUiState(
    val cargando: Boolean = true,
    val categorias: List<Categoria> = emptyList(),
    val error: String? = null,
    val esAdmin: Boolean = false,
    val porEliminar: Categoria? = null,
    val mensaje: String? = null
)
