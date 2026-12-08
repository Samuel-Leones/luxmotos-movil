package co.edu.iub.luxmotosmovil.domain.repository

import co.edu.iub.luxmotosmovil.domain.model.Indicadores

interface PanelRepository {
    suspend fun indicadores(): Indicadores
}
