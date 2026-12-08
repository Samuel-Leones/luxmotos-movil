package co.edu.iub.luxmotosmovil.data.remote.request

import co.edu.iub.luxmotosmovil.domain.model.Proveedor

data class ProveedorRequest(
    val nombre: String,
    val contacto: String,
    val telefono: String,
    val correo: String
)

fun Proveedor.toRequest() = ProveedorRequest(
    nombre = nombre.trim(),
    contacto = contacto.trim(),
    telefono = telefono.trim(),
    correo = correo.trim()
)
