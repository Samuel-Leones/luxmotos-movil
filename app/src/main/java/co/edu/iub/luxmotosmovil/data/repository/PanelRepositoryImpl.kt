package co.edu.iub.luxmotosmovil.data.repository

import co.edu.iub.luxmotosmovil.data.remote.PanelApi
import co.edu.iub.luxmotosmovil.data.remote.dto.toDomain
import co.edu.iub.luxmotosmovil.data.remote.llamar
import co.edu.iub.luxmotosmovil.domain.model.Indicadores
import co.edu.iub.luxmotosmovil.domain.repository.PanelRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PanelRepositoryImpl @Inject constructor(
    private val api: PanelApi
) : PanelRepository {

    override suspend fun indicadores(): Indicadores = llamar { api.estadisticas() }.toDomain()
}
