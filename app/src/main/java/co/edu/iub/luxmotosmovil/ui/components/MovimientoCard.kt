package co.edu.iub.luxmotosmovil.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.domain.model.Movimiento
import co.edu.iub.luxmotosmovil.ui.theme.RojoStock
import co.edu.iub.luxmotosmovil.ui.theme.VerdeStock

@Composable
fun MovimientoCard(movimiento: Movimiento, modifier: Modifier = Modifier) {
    val esEntrada = movimiento.tipo == "ENTRADA"
    val titulo = (if (esEntrada) "+" else "−") + movimiento.cantidad + " " +
        if (esEntrada) "Entrada" else "Salida"

    Card(modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    titulo,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (esEntrada) VerdeStock else RojoStock
                )
                Text(fechaCorta(movimiento.fecha), style = MaterialTheme.typography.bodySmall)
            }
            if (movimiento.motivo.isNotBlank()) Text(movimiento.motivo)
            val detalle = buildList {
                add("Stock resultante: ${movimiento.stockResultante}")
                if (movimiento.usuario.isNotBlank()) add("Por: ${movimiento.usuario}")
            }.joinToString("  ·  ")
            Text(detalle, style = MaterialTheme.typography.bodySmall)
        }
    }
}
