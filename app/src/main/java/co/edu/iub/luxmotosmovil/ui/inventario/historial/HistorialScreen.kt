package co.edu.iub.luxmotosmovil.ui.inventario.historial

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.EtiquetaStock
import co.edu.iub.luxmotosmovil.ui.components.MovimientoCard
import co.edu.iub.luxmotosmovil.ui.components.SinDatos

@Composable
fun HistorialScreen(
    uiState: HistorialUiState,
    onReintentar: () -> Unit,
    onMovimiento: () -> Unit,
    onAtras: () -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Historial de movimientos", onAtras) }) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.producto != null,
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            Column(Modifier.padding(padding).fillMaxSize()) {
                uiState.producto?.let { producto ->
                    Card(Modifier.fillMaxWidth().padding(16.dp)) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(
                                    producto.nombre,
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.weight(1f)
                                )
                                EtiquetaStock(producto.estadoStock)
                            }
                            Text("Stock actual: ${producto.stockActual}  (mínimo ${producto.stockMinimo})")
                            Button(onClick = onMovimiento, modifier = Modifier.fillMaxWidth()) {
                                Text("Registrar entrada / salida")
                            }
                        }
                    }
                }
                if (uiState.movimientos.isEmpty()) {
                    SinDatos("Este producto aún no tiene movimientos.")
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.movimientos, key = { it.id }) { m -> MovimientoCard(m) }
                    }
                }
            }
        }
    }
}
