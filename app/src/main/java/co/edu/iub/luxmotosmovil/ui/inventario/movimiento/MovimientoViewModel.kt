package co.edu.iub.luxmotosmovil.ui.inventario.movimiento

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.model.NuevoMovimiento
import co.edu.iub.luxmotosmovil.domain.model.TipoMovimiento
import co.edu.iub.luxmotosmovil.domain.model.validar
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
class MovimientoViewModel @Inject constructor(
    private val inventario: InventarioRepository,
    private val productos: ProductoRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val productoId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(MovimientoUiState())
    val uiState: StateFlow<MovimientoUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { productos.obtener(productoId) }
                .onSuccess { p -> _uiState.update { it.copy(cargando = false, producto = p) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun onTipoChange(tipo: TipoMovimiento) = _uiState.update { it.copy(tipo = tipo, error = null) }
    fun onCantidadChange(v: String) = _uiState.update { it.copy(cantidad = v.filter { c -> c.isDigit() }, error = null) }
    fun onMotivoChange(v: String) = _uiState.update { it.copy(motivo = v, error = null) }

    fun registrar() {
        val s = _uiState.value
        val producto = s.producto ?: return
        if (s.guardando) return
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null) }
            intentar {
                val movimiento = NuevoMovimiento(
                    productoId = producto.id,
                    tipo = s.tipo,
                    cantidad = s.cantidad.toIntOrNull() ?: 0,
                    motivo = s.motivo.trim()
                )

                movimiento.validar(producto.stockActual)
                inventario.registrar(movimiento)
            }
                .onSuccess { _uiState.update { it.copy(guardando = false, registrado = true) } }
                .onFailure { e -> _uiState.update { it.copy(guardando = false, error = e.mensajeUsuario()) } }
        }
    }
}
