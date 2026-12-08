package co.edu.iub.luxmotosmovil.data.remote.dto

import co.edu.iub.luxmotosmovil.domain.model.Cliente
import co.edu.iub.luxmotosmovil.domain.model.Compra

data class ClienteDto(
    val id: Int,
    val nombre: String,
    val documento: String,
    val telefono: String,
    val correo: String,
    val direccion: String
)

data class CompraDto(
    val id: Int,
    val fecha: String,
    val total: Double,
    val estado: String
)

fun ClienteDto.toDomain() = Cliente(
    id = id,
    nombre = nombre,
    documento = documento,
    telefono = telefono,
    correo = correo,
    direccion = direccion
)

fun CompraDto.toDomain() = Compra(id = id, fecha = fecha, total = total, estado = estado)
