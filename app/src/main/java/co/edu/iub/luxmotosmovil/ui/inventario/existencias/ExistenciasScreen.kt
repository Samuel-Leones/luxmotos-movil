package co.edu.iub.luxmotosmovil.ui.inventario.existencias

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.ExistenciaCard
import co.edu.iub.luxmotosmovil.ui.components.SinDatos

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExistenciasScreen(
    uiState: ExistenciasUiState,
    onFiltroChange: (FiltroStock) -> Unit,
    onReintentar: () -> Unit,
    onHistorial: (Int) -> Unit,
    onAtras: () -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Inventario", onAtras) }) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.productos.isNotEmpty(),
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            Column(Modifier.padding(padding).fillMaxSize()) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FiltroStock.entries.forEach { filtro ->
                        FilterChip(
                            selected = uiState.filtro == filtro,
                            onClick = { onFiltroChange(filtro) },
                            label = { Text(filtro.etiqueta) }
                        )
                    }
                }
                if (uiState.visibles.isEmpty()) {
                    SinDatos("No hay productos para este filtro.")
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.visibles, key = { it.id }) { producto ->
                            ExistenciaCard(producto, onClick = { onHistorial(producto.id) })
                        }
                    }
                }
            }
        }
    }
}
