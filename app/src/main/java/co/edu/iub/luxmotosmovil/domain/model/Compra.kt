package co.edu.iub.luxmotosmovil.domain.model

data class Compra(
    val id: Int,
    val fecha: String,
    val total: Double,
    val estado: String
)
