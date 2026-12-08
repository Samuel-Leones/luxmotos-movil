package co.edu.iub.luxmotosmovil.ui.productos.lista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
class ProductosViewModel @Inject constructor(
    private val repositorio: ProductoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductosUiState())
    val uiState: StateFlow<ProductosUiState> = _uiState.asStateFlow()

    fun onBusquedaChange(texto: String) = _uiState.update { it.copy(busqueda = texto) }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { repositorio.listar() }
                .onSuccess { lista -> _uiState.update { it.copy(cargando = false, productos = lista) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }
}
