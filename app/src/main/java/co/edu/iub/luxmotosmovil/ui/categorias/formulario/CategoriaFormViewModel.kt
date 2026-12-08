package co.edu.iub.luxmotosmovil.ui.categorias.formulario

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.model.Categoria
import co.edu.iub.luxmotosmovil.domain.model.validar
import co.edu.iub.luxmotosmovil.domain.repository.CategoriaRepository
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
class CategoriaFormViewModel @Inject constructor(
    private val repositorio: CategoriaRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val categoriaId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(
        CategoriaFormUiState(esEdicion = categoriaId > 0, cargando = categoriaId > 0)
    )
    val uiState: StateFlow<CategoriaFormUiState> = _uiState.asStateFlow()

    init {
        if (categoriaId > 0) cargar()
    }

    private fun cargar() {
        viewModelScope.launch {
            intentar { repositorio.obtener(categoriaId) }
                .onSuccess { c ->
                    _uiState.update { it.copy(cargando = false, nombre = c.nombre, descripcion = c.descripcion) }
                }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun onNombreChange(v: String) = _uiState.update { it.copy(nombre = v, error = null) }
    fun onDescripcionChange(v: String) = _uiState.update { it.copy(descripcion = v, error = null) }

    fun guardar() {
        val s = _uiState.value
        if (s.guardando) return
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null) }
            intentar {
                val categoria = Categoria(
                    id = if (s.esEdicion) categoriaId else 0,
                    nombre = s.nombre.trim(),
                    descripcion = s.descripcion.trim()
                )
                categoria.validar()
                if (s.esEdicion) repositorio.actualizar(categoria) else repositorio.crear(categoria)
            }
                .onSuccess { _uiState.update { it.copy(guardando = false, guardado = true) } }
                .onFailure { e -> _uiState.update { it.copy(guardando = false, error = e.mensajeUsuario()) } }
        }
    }
}
