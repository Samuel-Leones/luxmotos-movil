package co.edu.iub.luxmotosmovil.ui.productos.formulario

import co.edu.iub.luxmotosmovil.domain.model.Categoria
import co.edu.iub.luxmotosmovil.domain.model.Proveedor

data class ProductoFormUiState(
    val esEdicion: Boolean = false,
    val cargando: Boolean = true,
    val guardando: Boolean = false,
    val error: String? = null,
    val codigo: String = "",
    val nombre: String = "",
    val descripcion: String = "",
    val precio: String = "",
    val stock: String = "0",
    val stockMinimo: String = "0",
    val categoriaId: Int? = null,
    val proveedorId: Int? = null,
    val categorias: List<Categoria> = emptyList(),
    val proveedores: List<Proveedor> = emptyList(),
    val guardado: Boolean = false
)
