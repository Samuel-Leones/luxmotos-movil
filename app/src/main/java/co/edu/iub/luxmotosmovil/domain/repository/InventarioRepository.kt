package co.edu.iub.luxmotosmovil.domain.repository

import co.edu.iub.luxmotosmovil.domain.model.Movimiento
import co.edu.iub.luxmotosmovil.domain.model.NuevoMovimiento

interface InventarioRepository {
    suspend fun registrar(movimiento: NuevoMovimiento)
    suspend fun historial(productoId: Int): List<Movimiento>
}
