package co.edu.iub.luxmotosmovil.data.repository

import co.edu.iub.luxmotosmovil.data.remote.CategoriasApi
import co.edu.iub.luxmotosmovil.data.remote.dto.toDomain
import co.edu.iub.luxmotosmovil.data.remote.llamar
import co.edu.iub.luxmotosmovil.data.remote.request.toRequest
import co.edu.iub.luxmotosmovil.domain.model.Categoria
import co.edu.iub.luxmotosmovil.domain.repository.CategoriaRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoriaRepositoryImpl @Inject constructor(
    private val api: CategoriasApi
) : CategoriaRepository {

    override suspend fun listar(): List<Categoria> = llamar { api.listar() }.map { it.toDomain() }

    override suspend fun obtener(id: Int): Categoria = llamar { api.obtener(id) }.toDomain()

    override suspend fun crear(categoria: Categoria) {
        llamar { api.crear(categoria.toRequest()) }
    }

    override suspend fun actualizar(categoria: Categoria) {
        llamar { api.actualizar(categoria.id, categoria.toRequest()) }
    }

    override suspend fun eliminar(id: Int) {
        llamar { api.eliminar(id) }
    }
}
