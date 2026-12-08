package co.edu.iub.luxmotosmovil.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.domain.model.EstadoStock
import co.edu.iub.luxmotosmovil.ui.theme.NaranjaStock
import co.edu.iub.luxmotosmovil.ui.theme.RojoStock
import co.edu.iub.luxmotosmovil.ui.theme.VerdeStock

@Composable
fun EtiquetaStock(estado: EstadoStock, modifier: Modifier = Modifier) {
    val (texto, color) = when (estado) {
        EstadoStock.DISPONIBLE -> "Disponible" to VerdeStock
        EstadoStock.BAJO -> "Stock bajo" to NaranjaStock
        EstadoStock.AGOTADO -> "Agotado" to RojoStock
    }
    Surface(color = color, shape = RoundedCornerShape(50), modifier = modifier) {
        Text(
            texto,
            color = Color.White,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
        )
    }
}
