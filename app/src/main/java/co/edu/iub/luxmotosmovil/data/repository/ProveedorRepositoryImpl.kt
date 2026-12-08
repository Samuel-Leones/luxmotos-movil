package co.edu.iub.luxmotosmovil.data.repository

import co.edu.iub.luxmotosmovil.data.remote.ProveedoresApi
import co.edu.iub.luxmotosmovil.data.remote.dto.toDomain
import co.edu.iub.luxmotosmovil.data.remote.llamar
import co.edu.iub.luxmotosmovil.data.remote.request.toRequest
import co.edu.iub.luxmotosmovil.domain.model.Proveedor
import co.edu.iub.luxmotosmovil.domain.repository.ProveedorRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProveedorRepositoryImpl @Inject constructor(
    private val api: ProveedoresApi
) : ProveedorRepository {

    override suspend fun listar(): List<Proveedor> = llamar { api.listar() }.map { it.toDomain() }

    override suspend fun obtener(id: Int): Proveedor = llamar { api.obtener(id) }.toDomain()

    override suspend fun crear(proveedor: Proveedor) {
        llamar { api.crear(proveedor.toRequest()) }
    }

    override suspend fun actualizar(proveedor: Proveedor) {
        llamar { api.actualizar(proveedor.id, proveedor.toRequest()) }
    }

    override suspend fun eliminar(id: Int) {
        llamar { api.eliminar(id) }
    }
}
