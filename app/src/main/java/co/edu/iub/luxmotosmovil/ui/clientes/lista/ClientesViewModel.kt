package co.edu.iub.luxmotosmovil.ui.clientes.lista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.data.SessionManager
import co.edu.iub.luxmotosmovil.domain.model.Cliente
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
class ClientesViewModel @Inject constructor(
    private val repositorio: ClienteRepository,
    session: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ClientesUiState(esAdmin = session.usuario.value?.esAdministrador == true)
    )
    val uiState: StateFlow<ClientesUiState> = _uiState.asStateFlow()

    fun onBusquedaChange(texto: String) = _uiState.update { it.copy(busqueda = texto) }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { repositorio.listar() }
                .onSuccess { lista -> _uiState.update { it.copy(cargando = false, clientes = lista) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun pedirEliminar(cliente: Cliente) = _uiState.update { it.copy(porEliminar = cliente) }

    fun cancelarEliminar() = _uiState.update { it.copy(porEliminar = null) }

    fun confirmarEliminar() {
        val cliente = _uiState.value.porEliminar ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(porEliminar = null) }
            intentar { repositorio.eliminar(cliente.id) }
                .onSuccess {
                    _uiState.update { it.copy(mensaje = "Cliente eliminado.") }
                    cargar()
                }
                .onFailure { e -> _uiState.update { it.copy(mensaje = e.mensajeUsuario()) } }
        }
    }

    fun mensajeMostrado() = _uiState.update { it.copy(mensaje = null) }
}
