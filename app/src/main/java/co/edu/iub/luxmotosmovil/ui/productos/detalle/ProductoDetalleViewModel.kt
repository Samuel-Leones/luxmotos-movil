package co.edu.iub.luxmotosmovil.ui.productos.detalle

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.data.SessionManager
import co.edu.iub.luxmotosmovil.domain.repository.ProductoRepository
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
class ProductoDetalleViewModel @Inject constructor(
    private val repositorio: ProductoRepository,
    session: SessionManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val productoId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(
        ProductoDetalleUiState(esAdmin = session.usuario.value?.esAdministrador == true)
    )
    val uiState: StateFlow<ProductoDetalleUiState> = _uiState.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { repositorio.obtener(productoId) }
                .onSuccess { p -> _uiState.update { it.copy(cargando = false, producto = p) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun pedirEliminar() = _uiState.update { it.copy(confirmandoEliminar = true) }

    fun cancelarEliminar() = _uiState.update { it.copy(confirmandoEliminar = false) }

    fun eliminar() {
        viewModelScope.launch {
            _uiState.update { it.copy(confirmandoEliminar = false) }
            intentar { repositorio.eliminar(productoId) }
                .onSuccess { _uiState.update { it.copy(eliminado = true) } }
                .onFailure { e -> _uiState.update { it.copy(mensaje = e.mensajeUsuario()) } }
        }
    }

    fun mensajeMostrado() = _uiState.update { it.copy(mensaje = null) }
}
