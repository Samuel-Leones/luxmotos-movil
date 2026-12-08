package co.edu.iub.luxmotosmovil.ui.inventario.movimiento

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import co.edu.iub.luxmotosmovil.domain.model.TipoMovimiento
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto
import co.edu.iub.luxmotosmovil.ui.components.Formulario

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovimientoScreen(
    uiState: MovimientoUiState,
    onTipoChange: (TipoMovimiento) -> Unit,
    onCantidadChange: (String) -> Unit,
    onMotivoChange: (String) -> Unit,
    onRegistrar: () -> Unit,
    onAtras: () -> Unit
) {
    Formulario(
        titulo = "Registrar movimiento",
        onAtras = onAtras,
        cargando = uiState.cargando,
        error = uiState.error,
        guardando = uiState.guardando,
        textoBoton = "Registrar",
        onGuardar = onRegistrar
    ) {
        uiState.producto?.let { p ->
            Text(p.nombre, style = MaterialTheme.typography.titleLarge)
            Text("Stock actual: ${p.stockActual}")
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TipoMovimiento.entries.forEach { tipo ->
                FilterChip(
                    selected = uiState.tipo == tipo,
                    onClick = { onTipoChange(tipo) },
                    label = { Text(tipo.etiqueta) }
                )
            }
        }
        CampoTexto(uiState.cantidad, onCantidadChange, "Cantidad", teclado = KeyboardType.Number)
        CampoTexto(uiState.motivo, onMotivoChange, "Motivo (compra, venta, ajuste…)", unaLinea = false)
    }
}
