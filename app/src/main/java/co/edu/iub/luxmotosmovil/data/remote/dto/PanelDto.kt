package co.edu.iub.luxmotosmovil.data.remote.dto

import co.edu.iub.luxmotosmovil.domain.model.Indicadores
import com.google.gson.annotations.SerializedName

data class PanelDto(
    @SerializedName("total_productos") val totalProductos: Int,
    @SerializedName("categorias_activas") val categoriasActivas: Int,
    @SerializedName("productos_stock_bajo") val productosStockBajo: Int,
    @SerializedName("productos_agotados") val productosAgotados: Int,
    @SerializedName("ventas_mes") val ventasMes: Double,
    @SerializedName("total_vendido") val totalVendido: Double,
    @SerializedName("total_clientes") val totalClientes: Int
)

fun PanelDto.toDomain() = Indicadores(
    totalProductos = totalProductos,
    categoriasActivas = categoriasActivas,
    stockBajo = productosStockBajo,
    agotados = productosAgotados,
    ventasMes = ventasMes,
    totalVendido = totalVendido,
    clientes = totalClientes
)
