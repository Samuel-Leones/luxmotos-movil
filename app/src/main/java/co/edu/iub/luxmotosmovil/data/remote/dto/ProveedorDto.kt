package co.edu.iub.luxmotosmovil.data.remote.dto

import co.edu.iub.luxmotosmovil.domain.model.Proveedor

data class ProveedorDto(
    val id: Int,
    val nombre: String,
    val contacto: String,
    val telefono: String,
    val correo: String
)

fun ProveedorDto.toDomain() = Proveedor(
    id = id,
    nombre = nombre,
    contacto = contacto,
    telefono = telefono,
    correo = correo
)
