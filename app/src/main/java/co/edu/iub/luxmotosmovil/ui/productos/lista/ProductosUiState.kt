package co.edu.iub.luxmotosmovil.ui.productos.lista

import co.edu.iub.luxmotosmovil.domain.model.Producto

data class ProductosUiState(
    val cargando: Boolean = true,
    val productos: List<Producto> = emptyList(),
    val busqueda: String = "",
    val error: String? = null
) {

    val visibles: List<Producto>
        get() {
            val texto = busqueda.trim()
            if (texto.isEmpty()) return productos
            return productos.filter {
                it.nombre.contains(texto, ignoreCase = true) ||
                    it.codigo.contains(texto, ignoreCase = true) ||
                    it.categoria.contains(texto, ignoreCase = true)
            }
        }
}
