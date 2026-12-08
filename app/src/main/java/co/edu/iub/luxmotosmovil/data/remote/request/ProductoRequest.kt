package co.edu.iub.luxmotosmovil.data.remote.request

import co.edu.iub.luxmotosmovil.domain.model.Producto
import com.google.gson.annotations.SerializedName

data class ProductoRequest(
    val codigo: String,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val stock: Int?,
    @SerializedName("stock_minimo") val stockMinimo: Int,
    @SerializedName("categoria_id") val categoriaId: Int?,
    @SerializedName("proveedor_id") val proveedorId: Int?
)

fun Producto.toRequest(incluirStock: Boolean) = ProductoRequest(
    codigo = codigo.trim(),
    nombre = nombre.trim(),
    descripcion = descripcion.trim(),
    precio = precio,
    stock = if (incluirStock) stockActual else null,
    stockMinimo = stockMinimo,
    categoriaId = categoriaId,
    proveedorId = proveedorId
)
