package co.edu.iub.luxmotosmovil.ui.categorias.lista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.data.SessionManager
import co.edu.iub.luxmotosmovil.domain.model.Categoria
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
class CategoriasViewModel @Inject constructor(
    private val repositorio: CategoriaRepository,
    session: SessionManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        CategoriasUiState(esAdmin = session.usuario.value?.esAdministrador == true)
    )
    val uiState: StateFlow<CategoriasUiState> = _uiState.asStateFlow()

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar { repositorio.listar() }
                .onSuccess { lista -> _uiState.update { it.copy(cargando = false, categorias = lista) } }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun pedirEliminar(categoria: Categoria) = _uiState.update { it.copy(porEliminar = categoria) }

    fun cancelarEliminar() = _uiState.update { it.copy(porEliminar = null) }

    fun confirmarEliminar() {
        val categoria = _uiState.value.porEliminar ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(porEliminar = null) }
            intentar { repositorio.eliminar(categoria.id) }
                .onSuccess {
                    _uiState.update { it.copy(mensaje = "Categoría eliminada.") }
                    cargar()
                }
                .onFailure { e -> _uiState.update { it.copy(mensaje = e.mensajeUsuario()) } }
        }
    }

    fun mensajeMostrado() = _uiState.update { it.copy(mensaje = null) }
}
