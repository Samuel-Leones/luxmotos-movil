package co.edu.iub.luxmotosmovil.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.domain.model.Cliente

@Composable
fun ClienteCard(
    cliente: Cliente,
    onClick: () -> Unit,
    onEditar: () -> Unit,
    onEliminar: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    Card(modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(
            Modifier.padding(start = 14.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(cliente.nombre, style = MaterialTheme.typography.titleMedium)
                Text("Documento: ${cliente.documento}", style = MaterialTheme.typography.bodySmall)
                if (cliente.telefono.isNotBlank()) {
                    Text("Tel: ${cliente.telefono}", style = MaterialTheme.typography.bodySmall)
                }
            }
            IconButton(onClick = onEditar) {
                Icon(Icons.Default.Edit, contentDescription = "Editar")
            }
            if (onEliminar != null) {
                IconButton(onClick = onEliminar) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                }
            }
        }
    }
}
