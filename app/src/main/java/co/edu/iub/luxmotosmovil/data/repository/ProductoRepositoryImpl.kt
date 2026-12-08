package co.edu.iub.luxmotosmovil.data.repository

import co.edu.iub.luxmotosmovil.data.remote.ProductosApi
import co.edu.iub.luxmotosmovil.data.remote.dto.toDomain
import co.edu.iub.luxmotosmovil.data.remote.llamar
import co.edu.iub.luxmotosmovil.data.remote.request.toRequest
import co.edu.iub.luxmotosmovil.domain.model.Producto
import co.edu.iub.luxmotosmovil.domain.repository.ProductoRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductoRepositoryImpl @Inject constructor(
    private val api: ProductosApi
) : ProductoRepository {

    override suspend fun listar(): List<Producto> = llamar { api.listar() }.map { it.toDomain() }

    override suspend fun obtener(id: Int): Producto = llamar { api.obtener(id) }.toDomain()

    override suspend fun crear(producto: Producto) {
        llamar { api.crear(producto.toRequest(incluirStock = true)) }
    }

    override suspend fun actualizar(producto: Producto) {
        llamar { api.actualizar(producto.id, producto.toRequest(incluirStock = false)) }
    }

    override suspend fun eliminar(id: Int) {
        llamar { api.eliminar(id) }
    }
}
