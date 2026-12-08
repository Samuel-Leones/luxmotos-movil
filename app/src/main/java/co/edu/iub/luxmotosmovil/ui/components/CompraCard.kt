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
import co.edu.iub.luxmotosmovil.domain.model.Compra

@Composable
fun CompraCard(compra: Compra, modifier: Modifier = Modifier) {
    Card(modifier.fillMaxWidth()) {
        Row(
            Modifier.fillMaxWidth().padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Venta #${compra.id}", style = MaterialTheme.typography.titleSmall)
                Text(fechaCorta(compra.fecha), style = MaterialTheme.typography.bodySmall)
            }
            Text(pesos(compra.total), style = MaterialTheme.typography.titleMedium)
        }
    }
}
