package co.edu.iub.luxmotosmovil.ui.clientes.historial

import co.edu.iub.luxmotosmovil.domain.model.Cliente
import co.edu.iub.luxmotosmovil.domain.model.Compra

data class ClienteHistorialUiState(
    val cargando: Boolean = true,
    val cliente: Cliente? = null,
    val compras: List<Compra> = emptyList(),
    val error: String? = null
) {
    val totalComprado: Double
        get() = compras.sumOf { it.total }
}
