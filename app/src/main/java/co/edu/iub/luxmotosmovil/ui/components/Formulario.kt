package co.edu.iub.luxmotosmovil.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Formulario(
    titulo: String,
    onAtras: () -> Unit,
    cargando: Boolean,
    error: String?,
    guardando: Boolean,
    textoBoton: String,
    onGuardar: () -> Unit,
    campos: @Composable ColumnScope.() -> Unit
) {
    Scaffold(topBar = { BarraSuperior(titulo, onAtras) }) { padding ->
        if (cargando) {
            Cargando(Modifier.padding(padding))
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .imePadding()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                campos()
                if (error != null) {
                    Text(error, color = MaterialTheme.colorScheme.error)
                }
                Button(
                    onClick = onGuardar,
                    enabled = !guardando,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (guardando) {
                        CircularProgressIndicator(
                            modifier = Modifier.padding(2.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Text(textoBoton)
                    }
                }
            }
        }
    }
}
