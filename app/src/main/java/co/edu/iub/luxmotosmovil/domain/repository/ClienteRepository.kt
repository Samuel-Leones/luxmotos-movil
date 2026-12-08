package co.edu.iub.luxmotosmovil.domain.repository

import co.edu.iub.luxmotosmovil.domain.model.Cliente
import co.edu.iub.luxmotosmovil.domain.model.Compra

interface ClienteRepository {
    suspend fun listar(): List<Cliente>
    suspend fun obtener(id: Int): Cliente
    suspend fun crear(cliente: Cliente)
    suspend fun actualizar(cliente: Cliente)
    suspend fun eliminar(id: Int)
    suspend fun compras(clienteId: Int): List<Compra>
}
