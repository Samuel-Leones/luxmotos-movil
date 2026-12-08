package co.edu.iub.luxmotosmovil.ui.autenticacion.login

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.model.validarCredenciales
import co.edu.iub.luxmotosmovil.domain.repository.AuthRepository
import co.edu.iub.luxmotosmovil.domain.repository.intentar
import co.edu.iub.luxmotosmovil.domain.repository.mensajeUsuario
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repositorio: AuthRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        LoginUiState(sesionVencida = savedStateHandle.get<Boolean>("expirada") ?: false)
    )
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onCorreoChange(valor: String) = _uiState.update { it.copy(correo = valor, error = null) }

    fun onContrasenaChange(valor: String) = _uiState.update { it.copy(contrasena = valor, error = null) }

    fun ingresar() {
        val actual = _uiState.value
        if (actual.cargando) return
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            val resultado = intentar {
                validarCredenciales(actual.correo, actual.contrasena)
                repositorio.iniciarSesion(actual.correo, actual.contrasena)
            }
            resultado
                .onSuccess { _uiState.update { it.copy(cargando = false, autenticado = true) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }
}
