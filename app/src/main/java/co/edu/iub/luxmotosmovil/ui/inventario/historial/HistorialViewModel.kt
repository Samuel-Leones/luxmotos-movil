package co.edu.iub.luxmotosmovil.ui.inventario.historial

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.repository.InventarioRepository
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
class HistorialViewModel @Inject constructor(
    private val inventario: InventarioRepository,
    private val productos: ProductoRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val productoId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(HistorialUiState())
    val uiState: StateFlow<HistorialUiState> = _uiState.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { productos.obtener(productoId) to inventario.historial(productoId) }
                .onSuccess { (producto, lista) ->
                    _uiState.update { it.copy(cargando = false, producto = producto, movimientos = lista) }
                }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }
}
