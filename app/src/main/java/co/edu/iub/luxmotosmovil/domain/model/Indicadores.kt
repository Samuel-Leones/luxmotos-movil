package co.edu.iub.luxmotosmovil.domain.model

data class Indicadores(
    val totalProductos: Int,
    val categoriasActivas: Int,
    val stockBajo: Int,
    val agotados: Int,
    val ventasMes: Double,
    val totalVendido: Double,
    val clientes: Int
)
