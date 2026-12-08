package co.edu.iub.luxmotosmovil.ui.proveedores.lista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.data.SessionManager
import co.edu.iub.luxmotosmovil.domain.model.Proveedor
import co.edu.iub.luxmotosmovil.domain.repository.ProveedorRepository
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
class ProveedoresViewModel @Inject constructor(
    private val repositorio: ProveedorRepository,
    session: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ProveedoresUiState(esAdmin = session.usuario.value?.esAdministrador == true)
    )
    val uiState: StateFlow<ProveedoresUiState> = _uiState.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { repositorio.listar() }
                .onSuccess { lista -> _uiState.update { it.copy(cargando = false, proveedores = lista) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun pedirEliminar(proveedor: Proveedor) = _uiState.update { it.copy(porEliminar = proveedor) }

    fun cancelarEliminar() = _uiState.update { it.copy(porEliminar = null) }

    fun confirmarEliminar() {
        val proveedor = _uiState.value.porEliminar ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(porEliminar = null) }
            intentar { repositorio.eliminar(proveedor.id) }
                .onSuccess {
                    _uiState.update { it.copy(mensaje = "Proveedor eliminado.") }
                    cargar()
                }
                .onFailure { e -> _uiState.update { it.copy(mensaje = e.mensajeUsuario()) } }
        }
    }

    fun mensajeMostrado() = _uiState.update { it.copy(mensaje = null) }
}
