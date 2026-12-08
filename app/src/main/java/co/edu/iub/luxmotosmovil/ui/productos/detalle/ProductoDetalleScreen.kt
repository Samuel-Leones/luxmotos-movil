package co.edu.iub.luxmotosmovil.ui.productos.detalle

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.DialogoConfirmar
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.EtiquetaStock
import co.edu.iub.luxmotosmovil.ui.components.MostrarMensaje
import co.edu.iub.luxmotosmovil.ui.components.pesos

@Composable
fun ProductoDetalleScreen(
    uiState: ProductoDetalleUiState,
    onReintentar: () -> Unit,
    onEditar: () -> Unit,
    onHistorial: () -> Unit,
    onMovimiento: () -> Unit,
    onPedirEliminar: () -> Unit,
    onConfirmarEliminar: () -> Unit,
    onCancelarEliminar: () -> Unit,
    onMensajeMostrado: () -> Unit,
    onAtras: () -> Unit
) {
    val snackbar = remember { SnackbarHostState() }
    MostrarMensaje(uiState.mensaje, snackbar, onMensajeMostrado)

    if (uiState.confirmandoEliminar) {
        DialogoConfirmar(
            titulo = "Eliminar producto",
            mensaje = "¿Seguro que quieres eliminar ${uiState.producto?.nombre ?: "este producto"}?",
            onConfirmar = onConfirmarEliminar,
            onCancelar = onCancelarEliminar
        )
    }

    Scaffold(
        topBar = { BarraSuperior("Detalle del producto", onAtras) },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.producto != null,
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            val p = uiState.producto
            if (p != null) {
                Column(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(
                                    p.nombre,
                                    style = MaterialTheme.typography.titleLarge,
                                    modifier = Modifier.weight(1f)
                                )
                                EtiquetaStock(p.estadoStock)
                            }
                            Text("Código: ${p.codigo}")
                            if (p.descripcion.isNotBlank()) Text(p.descripcion)
                            Text("Precio: ${pesos(p.precio)}", style = MaterialTheme.typography.titleMedium)
                            Text("Stock actual: ${p.stockActual}  (mínimo ${p.stockMinimo})")
                            Text("Categoría: ${p.categoria.ifBlank { "—" }}")
                            Text("Proveedor: ${p.proveedor.ifBlank { "—" }}")
                        }
                    }

                    Button(onClick = onMovimiento, modifier = Modifier.fillMaxWidth()) {
                        Text("Registrar entrada / salida")
                    }
                    OutlinedButton(onClick = onHistorial, modifier = Modifier.fillMaxWidth()) {
                        Text("Ver historial de movimientos")
                    }
                    OutlinedButton(onClick = onEditar, modifier = Modifier.fillMaxWidth()) {
                        Text("Editar producto")
                    }
                    if (uiState.esAdmin) {
                        OutlinedButton(onClick = onPedirEliminar, modifier = Modifier.fillMaxWidth()) {
                            Text("Eliminar producto", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}
