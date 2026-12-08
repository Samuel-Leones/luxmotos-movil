package co.edu.iub.luxmotosmovil.ui.clientes.formulario

data class ClienteFormUiState(
    val esEdicion: Boolean = false,
    val cargando: Boolean = false,
    val guardando: Boolean = false,
    val error: String? = null,
    val nombre: String = "",
    val documento: String = "",
    val telefono: String = "",
    val correo: String = "",
    val direccion: String = "",
    val guardado: Boolean = false
)
