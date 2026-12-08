package co.edu.iub.luxmotosmovil.ui.autenticacion.perfil

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior

@Composable
fun PerfilScreen(
    uiState: PerfilUiState,
    onCerrarSesion: () -> Unit,
    onAtras: () -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Mi perfil", onAtras) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val usuario = uiState.usuario
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(usuario?.nombre ?: "—", style = MaterialTheme.typography.titleLarge)
                    Text(usuario?.correo ?: "—")
                    Text("Rol: ${usuario?.rol ?: "—"}", style = MaterialTheme.typography.bodySmall)
                    if (usuario?.esAdministrador == true) {
                        Text(
                            "Puedes eliminar categorías, proveedores, clientes y productos.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    } else {
                        Text(
                            "Los empleados pueden consultar, crear y editar, pero no eliminar.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
            Button(onClick = onCerrarSesion, modifier = Modifier.fillMaxWidth()) {
                Text("Cerrar sesión")
            }
        }
    }
}
