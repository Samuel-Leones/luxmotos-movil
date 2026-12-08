package co.edu.iub.luxmotosmovil.ui.panel

import co.edu.iub.luxmotosmovil.domain.model.Indicadores

data class PanelUiState(
    val cargando: Boolean = true,
    val indicadores: Indicadores? = null,
    val error: String? = null
)
