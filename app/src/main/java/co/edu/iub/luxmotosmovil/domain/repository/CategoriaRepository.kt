package co.edu.iub.luxmotosmovil.domain.repository

import co.edu.iub.luxmotosmovil.domain.model.Categoria

interface CategoriaRepository {
    suspend fun listar(): List<Categoria>
    suspend fun obtener(id: Int): Categoria
    suspend fun crear(categoria: Categoria)
    suspend fun actualizar(categoria: Categoria)
    suspend fun eliminar(id: Int)
}
