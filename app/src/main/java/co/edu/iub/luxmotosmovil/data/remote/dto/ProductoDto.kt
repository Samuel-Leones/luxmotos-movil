package co.edu.iub.luxmotosmovil.data.remote.dto

import co.edu.iub.luxmotosmovil.domain.model.Producto
import com.google.gson.annotations.SerializedName

data class ProductoDto(
    val id: Int,
    val codigo: String,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val stock: Int,
    @SerializedName("stock_minimo") val stockMinimo: Int,
    @SerializedName("categoria_id") val categoriaId: Int,
    val categoria: String,
    @SerializedName("proveedor_id") val proveedorId: Int?,
    val proveedor: String,
    val activo: Boolean
)

fun ProductoDto.toDomain() = Producto(
    id = id,
    codigo = codigo,
    nombre = nombre,
    descripcion = descripcion,
    precio = precio,
    stockActual = stock,
    stockMinimo = stockMinimo,
    categoriaId = categoriaId,
    categoria = categoria,
    proveedorId = proveedorId,
    proveedor = proveedor
)
