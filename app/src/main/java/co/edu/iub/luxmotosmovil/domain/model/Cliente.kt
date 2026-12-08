package co.edu.iub.luxmotosmovil.domain.model

data class Cliente(
    val id: Int = 0,
    val nombre: String,
    val documento: String,
    val telefono: String = "",
    val correo: String = "",
    val direccion: String = ""
)
