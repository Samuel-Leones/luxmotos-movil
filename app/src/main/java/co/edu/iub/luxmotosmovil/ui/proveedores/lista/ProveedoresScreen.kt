package co.edu.iub.luxmotosmovil.ui.proveedores.lista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.domain.model.Proveedor
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.DialogoConfirmar
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.MostrarMensaje
import co.edu.iub.luxmotosmovil.ui.components.ProveedorCard
import co.edu.iub.luxmotosmovil.ui.components.SinDatos

@Composable
fun ProveedoresScreen(
    uiState: ProveedoresUiState,
    onReintentar: () -> Unit,
    onNuevo: () -> Unit,
    onEditar: (Int) -> Unit,
    onPedirEliminar: (Proveedor) -> Unit,
    onConfirmarEliminar: () -> Unit,
    onCancelarEliminar: () -> Unit,
    onMensajeMostrado: () -> Unit,
    onAtras: () -> Unit
) {
    val snackbar = remember { SnackbarHostState() }
    MostrarMensaje(uiState.mensaje, snackbar, onMensajeMostrado)

    uiState.porEliminar?.let { proveedor ->
        DialogoConfirmar(
            titulo = "Eliminar proveedor",
            mensaje = "¿Eliminar al proveedor ${proveedor.nombre}?",
            onConfirmar = onConfirmarEliminar,
            onCancelar = onCancelarEliminar
        )
    }

    Scaffold(
        topBar = { BarraSuperior("Proveedores", onAtras) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            FloatingActionButton(onClick = onNuevo) {
                Icon(Icons.Default.Add, contentDescription = "Nuevo proveedor")
            }
        }
    ) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.proveedores.isNotEmpty(),
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            if (uiState.proveedores.isEmpty()) {
                SinDatos("Aún no hay proveedores. Toca + para crear el primero.", Modifier.padding(padding))
            } else {
                LazyColumn(
                    modifier = Modifier.padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(uiState.proveedores, key = { it.id }) { proveedor ->
                        ProveedorCard(
                            proveedor = proveedor,
                            onEditar = { onEditar(proveedor.id) },
                            onEliminar = if (uiState.esAdmin) ({ onPedirEliminar(proveedor) }) else null
                        )
                    }
                }
            }
        }
    }
}
