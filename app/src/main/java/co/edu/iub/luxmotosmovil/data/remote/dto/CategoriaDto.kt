package co.edu.iub.luxmotosmovil.data.remote.dto

import co.edu.iub.luxmotosmovil.domain.model.Categoria

data class CategoriaDto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val activo: Boolean
)

fun CategoriaDto.toDomain() = Categoria(id = id, nombre = nombre, descripcion = descripcion)
