package co.edu.iub.luxmotosmovil.ui.clientes.historial

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
class ClienteHistorialViewModel @Inject constructor(
    private val repositorio: ClienteRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val clienteId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(ClienteHistorialUiState())
    val uiState: StateFlow<ClienteHistorialUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { repositorio.obtener(clienteId) to repositorio.compras(clienteId) }
                .onSuccess { (cliente, compras) ->
                    _uiState.update { it.copy(cargando = false, cliente = cliente, compras = compras) }
                }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }
}
