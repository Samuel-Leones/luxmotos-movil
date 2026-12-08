package co.edu.iub.luxmotosmovil.ui.autenticacion.perfil

import androidx.lifecycle.ViewModel
import co.edu.iub.luxmotosmovil.data.SessionManager
import co.edu.iub.luxmotosmovil.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@HiltViewModel
class PerfilViewModel @Inject constructor(
    private val repositorio: AuthRepository,
    session: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(PerfilUiState(usuario = session.usuario.value))
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    fun cerrarSesion() {
        repositorio.cerrarSesion()
        _uiState.update { it.copy(sesionCerrada = true) }
    }
}
