package co.edu.iub.luxmotosmovil.data.repository

import co.edu.iub.luxmotosmovil.data.remote.InventarioApi
import co.edu.iub.luxmotosmovil.data.remote.dto.toDomain
import co.edu.iub.luxmotosmovil.data.remote.llamar
import co.edu.iub.luxmotosmovil.data.remote.request.toRequest
import co.edu.iub.luxmotosmovil.domain.model.Movimiento
import co.edu.iub.luxmotosmovil.domain.model.NuevoMovimiento
import co.edu.iub.luxmotosmovil.domain.repository.InventarioRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InventarioRepositoryImpl @Inject constructor(
    private val api: InventarioApi
) : InventarioRepository {

    override suspend fun registrar(movimiento: NuevoMovimiento) {
        llamar { api.registrar(movimiento.toRequest()) }
    }

    override suspend fun historial(productoId: Int): List<Movimiento> =
        llamar { api.movimientos(productoId) }.map { it.toDomain() }
}
