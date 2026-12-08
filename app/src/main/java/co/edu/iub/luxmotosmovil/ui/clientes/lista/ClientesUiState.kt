package co.edu.iub.luxmotosmovil.ui.clientes.lista

import co.edu.iub.luxmotosmovil.domain.model.Cliente

data class ClientesUiState(
    val cargando: Boolean = true,
    val clientes: List<Cliente> = emptyList(),
    val busqueda: String = "",
    val error: String? = null,
    val esAdmin: Boolean = false,
    val porEliminar: Cliente? = null,
    val mensaje: String? = null
) {
    val visibles: List<Cliente>
        get() {
            val texto = busqueda.trim()
            if (texto.isEmpty()) return clientes
            return clientes.filter {
                it.nombre.contains(texto, ignoreCase = true) || it.documento.contains(texto, ignoreCase = true)
            }
        }
}
