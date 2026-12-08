package co.edu.iub.luxmotosmovil.ui.inventario.existencias

import co.edu.iub.luxmotosmovil.domain.model.EstadoStock
import co.edu.iub.luxmotosmovil.domain.model.Producto

enum class FiltroStock(val etiqueta: String) {
    TODOS("Todos"),
    BAJO("Stock bajo"),
    AGOTADO("Agotados")
}

data class ExistenciasUiState(
    val cargando: Boolean = true,
    val productos: List<Producto> = emptyList(),
    val filtro: FiltroStock = FiltroStock.TODOS,
    val error: String? = null
) {
    val visibles: List<Producto>
        get() = when (filtro) {
            FiltroStock.TODOS -> productos
            FiltroStock.BAJO -> productos.filter { it.estadoStock == EstadoStock.BAJO }
            FiltroStock.AGOTADO -> productos.filter { it.estadoStock == EstadoStock.AGOTADO }
        }
}
