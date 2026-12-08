package co.edu.iub.luxmotosmovil.ui.autenticacion.registro

data class RegistroUiState(
    val nombre: String = "",
    val correo: String = "",
    val contrasena: String = "",
    val confirmar: String = "",
    val cargando: Boolean = false,
    val error: String? = null,
    val registrado: Boolean = false
)
