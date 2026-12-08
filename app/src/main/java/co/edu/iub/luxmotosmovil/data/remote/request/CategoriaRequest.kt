package co.edu.iub.luxmotosmovil.data.remote.request

import co.edu.iub.luxmotosmovil.domain.model.Categoria

data class CategoriaRequest(
    val nombre: String,
    val descripcion: String
)

fun Categoria.toRequest() = CategoriaRequest(nombre = nombre.trim(), descripcion = descripcion.trim())
