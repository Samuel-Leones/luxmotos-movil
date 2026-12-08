package co.edu.iub.luxmotosmovil.data.remote.dto

import co.edu.iub.luxmotosmovil.domain.model.Movimiento
import com.google.gson.annotations.SerializedName

data class MovimientoDto(
    val id: Int,
    @SerializedName("producto_id") val productoId: Int,
    val fecha: String,
    val tipo: String,
    val cantidad: Int,
    @SerializedName("stock_resultante") val stockResultante: Int,
    val motivo: String,
    val usuario: String
)

fun MovimientoDto.toDomain() = Movimiento(
    id = id,
    fecha = fecha,
    tipo = tipo,
    cantidad = cantidad,
    stockResultante = stockResultante,
    motivo = motivo,
    usuario = usuario
)
