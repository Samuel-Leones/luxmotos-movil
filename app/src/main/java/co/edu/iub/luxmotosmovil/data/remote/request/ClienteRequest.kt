package co.edu.iub.luxmotosmovil.data.remote.request

import co.edu.iub.luxmotosmovil.domain.model.Cliente

data class ClienteRequest(
    val nombre: String,
    val documento: String,
    val telefono: String,
    val correo: String,
    val direccion: String
)

fun Cliente.toRequest() = ClienteRequest(
    nombre = nombre.trim(),
    documento = documento.trim(),
    telefono = telefono.trim(),
    correo = correo.trim(),
    direccion = direccion.trim()
)
