package co.edu.iub.luxmotosmovil.ui.autenticacion.registro

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.model.validarRegistro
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
class RegistroViewModel @Inject constructor(
    private val repositorio: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegistroUiState())
    val uiState: StateFlow<RegistroUiState> = _uiState.asStateFlow()

    fun onNombreChange(valor: String) = _uiState.update { it.copy(nombre = valor, error = null) }
    fun onCorreoChange(valor: String) = _uiState.update { it.copy(correo = valor, error = null) }
    fun onContrasenaChange(valor: String) = _uiState.update { it.copy(contrasena = valor, error = null) }
    fun onConfirmarChange(valor: String) = _uiState.update { it.copy(confirmar = valor, error = null) }

    fun registrar() {
        val actual = _uiState.value
        if (actual.cargando) return
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar {
                validarRegistro(actual.nombre, actual.correo, actual.contrasena, actual.confirmar)
                repositorio.registrar(actual.nombre, actual.correo, actual.contrasena)
            }
                .onSuccess { _uiState.update { it.copy(cargando = false, registrado = true) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }
}
