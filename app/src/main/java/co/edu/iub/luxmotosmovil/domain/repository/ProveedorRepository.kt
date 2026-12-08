package co.edu.iub.luxmotosmovil.domain.repository

import co.edu.iub.luxmotosmovil.domain.model.Proveedor

interface ProveedorRepository {
    suspend fun listar(): List<Proveedor>
    suspend fun obtener(id: Int): Proveedor
    suspend fun crear(proveedor: Proveedor)
    suspend fun actualizar(proveedor: Proveedor)
    suspend fun eliminar(id: Int)
}
