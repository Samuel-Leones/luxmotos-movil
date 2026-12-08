package co.edu.iub.luxmotosmovil.ui.categorias.formulario

data class CategoriaFormUiState(
    val esEdicion: Boolean = false,
    val cargando: Boolean = false,
    val guardando: Boolean = false,
    val error: String? = null,
    val nombre: String = "",
    val descripcion: String = "",
    val guardado: Boolean = false
)
