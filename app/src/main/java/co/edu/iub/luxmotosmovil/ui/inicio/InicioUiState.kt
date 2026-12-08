package co.edu.iub.luxmotosmovil.ui.inicio

import co.edu.iub.luxmotosmovil.domain.model.Usuario

data class InicioUiState(
    val usuario: Usuario? = null,
    val sesionCerrada: Boolean = false
)
