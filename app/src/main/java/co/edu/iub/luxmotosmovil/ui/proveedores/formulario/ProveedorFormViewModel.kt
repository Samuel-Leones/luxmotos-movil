package co.edu.iub.luxmotosmovil.ui.proveedores.formulario

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.model.Proveedor
import co.edu.iub.luxmotosmovil.domain.model.validar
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
class ProveedorFormViewModel @Inject constructor(
    private val repositorio: ProveedorRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val proveedorId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(
        ProveedorFormUiState(esEdicion = proveedorId > 0, cargando = proveedorId > 0)
    )
    val uiState: StateFlow<ProveedorFormUiState> = _uiState.asStateFlow()

    init {
        if (proveedorId > 0) cargar()
    }

    private fun cargar() {
        viewModelScope.launch {
            intentar { repositorio.obtener(proveedorId) }
                .onSuccess { p ->
                    _uiState.update {
                        it.copy(
                            cargando = false,
                            nombre = p.nombre,
                            contacto = p.contacto,
                            telefono = p.telefono,
                            correo = p.correo
                        )
                    }
                }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun onNombreChange(v: String) = _uiState.update { it.copy(nombre = v, error = null) }
    fun onContactoChange(v: String) = _uiState.update { it.copy(contacto = v, error = null) }
    fun onTelefonoChange(v: String) = _uiState.update { it.copy(telefono = v, error = null) }
    fun onCorreoChange(v: String) = _uiState.update { it.copy(correo = v, error = null) }

    fun guardar() {
        val s = _uiState.value
        if (s.guardando) return
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null) }
            intentar {
                val proveedor = Proveedor(
                    id = if (s.esEdicion) proveedorId else 0,
                    nombre = s.nombre.trim(),
                    contacto = s.contacto.trim(),
                    telefono = s.telefono.trim(),
                    correo = s.correo.trim()
                )
                proveedor.validar()
                if (s.esEdicion) repositorio.actualizar(proveedor) else repositorio.crear(proveedor)
            }
                .onSuccess { _uiState.update { it.copy(guardando = false, guardado = true) } }
                .onFailure { e -> _uiState.update { it.copy(guardando = false, error = e.mensajeUsuario()) } }
        }
    }
}
