package co.edu.iub.luxmotosmovil.domain.model

data class Proveedor(
    val id: Int = 0,
    val nombre: String,
    val contacto: String = "",
    val telefono: String = "",
    val correo: String = ""
)
