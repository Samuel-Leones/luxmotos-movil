package co.edu.iub.luxmotosmovil.ui.proveedores.formulario

data class ProveedorFormUiState(
    val esEdicion: Boolean = false,
    val cargando: Boolean = false,
    val guardando: Boolean = false,
    val error: String? = null,
    val nombre: String = "",
    val contacto: String = "",
    val telefono: String = "",
    val correo: String = "",
    val guardado: Boolean = false
)
