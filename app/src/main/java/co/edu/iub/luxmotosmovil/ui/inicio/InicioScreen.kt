@file:OptIn(ExperimentalMaterial3Api::class)

package co.edu.iub.luxmotosmovil.ui.inicio

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior

private data class Modulo(val icono: String, val titulo: String, val detalle: String, val accion: () -> Unit)

@Composable
fun InicioScreen(
    uiState: InicioUiState,
    onPanel: () -> Unit,
    onProductos: () -> Unit,
    onCategorias: () -> Unit,
    onProveedores: () -> Unit,
    onClientes: () -> Unit,
    onInventario: () -> Unit,
    onPerfil: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    val modulos = listOf(
        Modulo("📊", "Panel", "Indicadores del negocio", onPanel),
        Modulo("🏍️", "Productos", "Catálogo, precios y stock", onProductos),
        Modulo("🏷️", "Categorías", "Tipos de producto", onCategorias),
        Modulo("🚚", "Proveedores", "Quién nos surte", onProveedores),
        Modulo("👤", "Clientes", "Datos e historial de compras", onClientes),
        Modulo("📦", "Inventario", "Existencias y movimientos", onInventario)
    )

    Scaffold(
        topBar = {
            BarraSuperior("LuxMotos") {
                TextButton(onClick = onPerfil) { Text("Perfil", color = Color.White) }
                TextButton(onClick = onCerrarSesion) { Text("Salir", color = Color.White) }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Hola, ${uiState.usuario?.nombre ?: ""}",
                style = MaterialTheme.typography.titleLarge
            )
            Text("¿Qué quieres hacer hoy?", style = MaterialTheme.typography.bodyMedium)

            modulos.forEach { modulo ->
                Card(Modifier.fillMaxWidth().clickable(onClick = modulo.accion)) {
                    Row(
                        Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(modulo.icono, style = MaterialTheme.typography.headlineMedium)
                        Column {
                            Text(modulo.titulo, style = MaterialTheme.typography.titleMedium)
                            Text(modulo.detalle, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
