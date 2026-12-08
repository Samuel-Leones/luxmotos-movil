package co.edu.iub.luxmotosmovil.ui.clientes.historial

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.CompraCard
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.SinDatos
import co.edu.iub.luxmotosmovil.ui.components.pesos

@Composable
fun ClienteHistorialScreen(
    uiState: ClienteHistorialUiState,
    onReintentar: () -> Unit,
    onAtras: () -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Historial de compras", onAtras) }) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.cliente != null,
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            Column(Modifier.padding(padding).fillMaxSize()) {
                uiState.cliente?.let { cliente ->
                    Card(Modifier.fillMaxWidth().padding(16.dp)) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(cliente.nombre, style = MaterialTheme.typography.titleLarge)
                            Text("Documento: ${cliente.documento}")
                            Text("Compras: ${uiState.compras.size}  ·  Total: ${pesos(uiState.totalComprado)}")
                        }
                    }
                }
                if (uiState.compras.isEmpty()) {
                    SinDatos("Este cliente aún no tiene compras registradas.")
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.compras, key = { it.id }) { compra -> CompraCard(compra) }
                    }
                }
            }
        }
    }
}
