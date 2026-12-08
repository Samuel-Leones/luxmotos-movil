package co.edu.iub.luxmotosmovil.domain.model

data class Usuario(
    val nombre: String,
    val correo: String,
    val rol: String
) {
    val esAdministrador: Boolean
        get() = rol == "ADMINISTRADOR" || rol == "SUPER_USUARIO"
}
