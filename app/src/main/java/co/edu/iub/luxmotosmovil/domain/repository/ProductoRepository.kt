package co.edu.iub.luxmotosmovil.domain.repository

import co.edu.iub.luxmotosmovil.domain.model.Producto

interface ProductoRepository {
    suspend fun listar(): List<Producto>
    suspend fun obtener(id: Int): Producto
    suspend fun crear(producto: Producto)
    suspend fun actualizar(producto: Producto)
    suspend fun eliminar(id: Int)
}
