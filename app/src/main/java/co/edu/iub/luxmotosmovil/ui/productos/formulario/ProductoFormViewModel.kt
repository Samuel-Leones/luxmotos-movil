package co.edu.iub.luxmotosmovil.ui.productos.formulario

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.edu.iub.luxmotosmovil.domain.model.Producto
import co.edu.iub.luxmotosmovil.domain.model.validar
import co.edu.iub.luxmotosmovil.domain.repository.CategoriaRepository
import co.edu.iub.luxmotosmovil.domain.repository.ProductoRepository
import co.edu.iub.luxmotosmovil.domain.repository.ProveedorRepository
import co.edu.iub.luxmotosmovil.domain.repository.ValidacionException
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
class ProductoFormViewModel @Inject constructor(
    private val productos: ProductoRepository,
    private val categorias: CategoriaRepository,
    private val proveedores: ProveedorRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val productoId: Int = savedStateHandle.get<Int>("id") ?: -1

    private val _uiState = MutableStateFlow(ProductoFormUiState(esEdicion = productoId > 0))
    val uiState: StateFlow<ProductoFormUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            intentar {
                val listaCategorias = categorias.listar()
                val listaProveedores = proveedores.listar()
                val existente = if (productoId > 0) productos.obtener(productoId) else null
                Triple(listaCategorias, listaProveedores, existente)
            }
                .onSuccess { (cats, provs, existente) ->
                    _uiState.update {
                        it.copy(
                            cargando = false,
                            categorias = cats,
                            proveedores = provs,
                            codigo = existente?.codigo ?: it.codigo,
                            nombre = existente?.nombre ?: it.nombre,
                            descripcion = existente?.descripcion ?: it.descripcion,
                            precio = existente?.precio?.let { precio -> formatearPrecio(precio) } ?: it.precio,
                            stock = existente?.stockActual?.toString() ?: it.stock,
                            stockMinimo = existente?.stockMinimo?.toString() ?: it.stockMinimo,
                            categoriaId = existente?.categoriaId ?: it.categoriaId,
                            proveedorId = existente?.proveedorId ?: it.proveedorId
                        )
                    }
                }
                .onFailure { e -> _uiState.update { it.copy(cargando = false, error = e.mensajeUsuario()) } }
        }
    }

    fun onCodigoChange(v: String) = _uiState.update { it.copy(codigo = v, error = null) }
    fun onNombreChange(v: String) = _uiState.update { it.copy(nombre = v, error = null) }
    fun onDescripcionChange(v: String) = _uiState.update { it.copy(descripcion = v, error = null) }
    fun onPrecioChange(v: String) = _uiState.update { it.copy(precio = v.filter { c -> c.isDigit() || c == '.' }, error = null) }
    fun onStockChange(v: String) = _uiState.update { it.copy(stock = v.filter { c -> c.isDigit() }, error = null) }
    fun onStockMinimoChange(v: String) = _uiState.update { it.copy(stockMinimo = v.filter { c -> c.isDigit() }, error = null) }
    fun onCategoriaChange(id: Int?) = _uiState.update { it.copy(categoriaId = id, error = null) }
    fun onProveedorChange(id: Int?) = _uiState.update { it.copy(proveedorId = id, error = null) }

    fun guardar() {
        val s = _uiState.value
        if (s.guardando) return
        viewModelScope.launch {
            _uiState.update { it.copy(guardando = true, error = null) }
            intentar {
                val producto = Producto(
                    id = if (s.esEdicion) productoId else 0,
                    codigo = s.codigo.trim(),
                    nombre = s.nombre.trim(),
                    descripcion = s.descripcion.trim(),
                    precio = s.precio.toDoubleOrNull()
                        ?: throw ValidacionException("Escribe un precio válido."),
                    stockActual = s.stock.toIntOrNull() ?: 0,
                    stockMinimo = s.stockMinimo.toIntOrNull() ?: 0,
                    categoriaId = s.categoriaId,
                    proveedorId = s.proveedorId
                )
                producto.validar()
                if (s.esEdicion) productos.actualizar(producto) else productos.crear(producto)
            }
                .onSuccess { _uiState.update { it.copy(guardando = false, guardado = true) } }
                .onFailure { e -> _uiState.update { it.copy(guardando = false, error = e.mensajeUsuario()) } }
        }
    }

    private fun formatearPrecio(valor: Double): String =
        if (valor % 1.0 == 0.0) valor.toLong().toString() else valor.toString()
}
