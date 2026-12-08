package co.edu.iub.luxmotosmovil.data.remote.request

import co.edu.iub.luxmotosmovil.domain.model.NuevoMovimiento
import com.google.gson.annotations.SerializedName

data class MovimientoRequest(
    @SerializedName("producto_id") val productoId: Int,
    val tipo: String,
    val cantidad: Int,
    val motivo: String
)

fun NuevoMovimiento.toRequest() = MovimientoRequest(
    productoId = productoId,
    tipo = tipo.name,
    cantidad = cantidad,
    motivo = motivo.trim()
)
