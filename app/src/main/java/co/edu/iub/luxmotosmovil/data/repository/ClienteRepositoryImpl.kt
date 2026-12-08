package co.edu.iub.luxmotosmovil.data.repository

import co.edu.iub.luxmotosmovil.data.remote.ClientesApi
import co.edu.iub.luxmotosmovil.data.remote.dto.toDomain
import co.edu.iub.luxmotosmovil.data.remote.llamar
import co.edu.iub.luxmotosmovil.data.remote.request.toRequest
import co.edu.iub.luxmotosmovil.domain.model.Cliente
import co.edu.iub.luxmotosmovil.domain.model.Compra
import co.edu.iub.luxmotosmovil.domain.repository.ClienteRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ClienteRepositoryImpl @Inject constructor(
    private val api: ClientesApi
) : ClienteRepository {

    override suspend fun listar(): List<Cliente> = llamar { api.listar() }.map { it.toDomain() }

    override suspend fun obtener(id: Int): Cliente = llamar { api.obtener(id) }.toDomain()

    override suspend fun crear(cliente: Cliente) {
        llamar { api.crear(cliente.toRequest()) }
    }

    override suspend fun actualizar(cliente: Cliente) {
        llamar { api.actualizar(cliente.id, cliente.toRequest()) }
    }

    override suspend fun eliminar(id: Int) {
        llamar { api.eliminar(id) }
    }

    override suspend fun compras(clienteId: Int): List<Compra> =
        llamar { api.compras(clienteId) }.map { it.toDomain() }
}
