package co.edu.iub.luxmotosmovil.ui.autenticacion.login

data class LoginUiState(
    val correo: String = "",
    val contrasena: String = "",
    val cargando: Boolean = false,
    val error: String? = null,
    val sesionVencida: Boolean = false,
    val autenticado: Boolean = false
)
