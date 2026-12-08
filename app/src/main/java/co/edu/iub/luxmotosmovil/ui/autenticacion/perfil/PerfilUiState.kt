package co.edu.iub.luxmotosmovil.ui.autenticacion.perfil

import co.edu.iub.luxmotosmovil.domain.model.Usuario

data class PerfilUiState(
    val usuario: Usuario? = null,
    val sesionCerrada: Boolean = false
)
