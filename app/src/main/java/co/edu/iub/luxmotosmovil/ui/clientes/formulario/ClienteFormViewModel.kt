package co.edu.iub.luxmotosmovil.ui.clientes.formulario

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.model.Cliente
import co.edu.iub.luxmotosmovil.domain.model.validar
import co.edu.iub.luxmotosmovil.domain.repository.ClienteRepository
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
class ClienteFormViewModel @Inject constructor(
    private val repositorio: ClienteRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val clienteId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(
        ClienteFormUiState(esEdicion = clienteId > 0, cargando = clienteId > 0)
    )
    val uiState: StateFlow<ClienteFormUiState> = _uiState.asStateFlow()

    init {
        if (clienteId > 0) cargar()
    }

    private fun cargar() {
        viewModelScope.launch {
            intentar { repositorio.obtener(clienteId) }
                .onSuccess { c ->
                    _uiState.update {
                        it.copy(
                            cargando = false,
                            nombre = c.nombre,
                            documento = c.documento,
                            telefono = c.telefono,
                            correo = c.correo,
                            direccion = c.direccion
                        )
                    }
                }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun onNombreChange(v: String) = _uiState.update { it.copy(nombre = v, error = null) }
    fun onDocumentoChange(v: String) = _uiState.update { it.copy(documento = v, error = null) }
    fun onTelefonoChange(v: String) = _uiState.update { it.copy(telefono = v, error = null) }
    fun onCorreoChange(v: String) = _uiState.update { it.copy(correo = v, error = null) }
    fun onDireccionChange(v: String) = _uiState.update { it.copy(direccion = v, error = null) }

    fun guardar() {
        val s = _uiState.value
        if (s.guardando) return
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null) }
            intentar {
                val cliente = Cliente(
                    id = if (s.esEdicion) clienteId else 0,
                    nombre = s.nombre.trim(),
                    documento = s.documento.trim(),
                    telefono = s.telefono.trim(),
                    correo = s.correo.trim(),
                    direccion = s.direccion.trim()
                )
                cliente.validar()
                if (s.esEdicion) repositorio.actualizar(cliente) else repositorio.crear(cliente)
            }
                .onSuccess { _uiState.update { it.copy(guardando = false, guardado = true) } }
                .onFailure { e -> _uiState.update { it.copy(guardando = false, error = e.mensajeUsuario()) } }
        }
    }
}
