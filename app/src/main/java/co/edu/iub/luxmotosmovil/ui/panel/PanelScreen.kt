package co.edu.iub.luxmotosmovil.ui.panel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.IndicadorCard
import co.edu.iub.luxmotosmovil.ui.components.pesos
import co.edu.iub.luxmotosmovil.ui.theme.NaranjaStock
import co.edu.iub.luxmotosmovil.ui.theme.RojoStock

@Composable
fun PanelScreen(
    uiState: PanelUiState,
    onReintentar: () -> Unit,
    onInventario: () -> Unit,
    onAtras: () -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Panel", onAtras) }) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.indicadores != null,
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            val datos = uiState.indicadores
            if (datos != null) {
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        IndicadorCard("Productos", datos.totalProductos.toString(), Modifier.weight(1f))
                        IndicadorCard("Categorías activas", datos.categoriasActivas.toString(), Modifier.weight(1f))
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        IndicadorCard(
                            "Stock bajo", datos.stockBajo.toString(), Modifier.weight(1f),
                            color = NaranjaStock, onClick = onInventario
                        )
                        IndicadorCard(
                            "Agotados", datos.agotados.toString(), Modifier.weight(1f),
                            color = RojoStock, onClick = onInventario
                        )
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        IndicadorCard("Ventas del mes", pesos(datos.ventasMes), Modifier.weight(1f))
                        IndicadorCard("Total vendido", pesos(datos.totalVendido), Modifier.weight(1f))
                    }
                    IndicadorCard("Clientes registrados", datos.clientes.toString())
                }
            }
        }
    }
}
