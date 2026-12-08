package co.edu.iub.luxmotosmovil.ui.clientes.lista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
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
import co.edu.iub.luxmotosmovil.domain.model.Cliente
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto
import co.edu.iub.luxmotosmovil.ui.components.ClienteCard
import co.edu.iub.luxmotosmovil.ui.components.DialogoConfirmar
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.MostrarMensaje
import co.edu.iub.luxmotosmovil.ui.components.SinDatos

@Composable
fun ClientesScreen(
    uiState: ClientesUiState,
    onBusquedaChange: (String) -> Unit,
    onReintentar: () -> Unit,
    onNuevo: () -> Unit,
    onEditar: (Int) -> Unit,
    onHistorial: (Int) -> Unit,
    onPedirEliminar: (Cliente) -> Unit,
    onConfirmarEliminar: () -> Unit,
    onCancelarEliminar: () -> Unit,
    onMensajeMostrado: () -> Unit,
    onAtras: () -> Unit
) {
    val snackbar = remember { SnackbarHostState() }
    MostrarMensaje(uiState.mensaje, snackbar, onMensajeMostrado)

    uiState.porEliminar?.let { cliente ->
        DialogoConfirmar(
            titulo = "Eliminar cliente",
            mensaje = "¿Eliminar a ${cliente.nombre}?",
            onConfirmar = onConfirmarEliminar,
            onCancelar = onCancelarEliminar
        )
    }

    Scaffold(
        topBar = { BarraSuperior("Clientes", onAtras) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            FloatingActionButton(onClick = onNuevo) {
                Icon(Icons.Default.Add, contentDescription = "Nuevo cliente")
            }
        }
    ) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.clientes.isNotEmpty(),
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            Column(Modifier.padding(padding).fillMaxSize()) {
                CampoTexto(
                    valor = uiState.busqueda,
                    onCambio = onBusquedaChange,
                    etiqueta = "Buscar por nombre o documento",
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)
                )
                if (uiState.visibles.isEmpty()) {
                    SinDatos(
                        if (uiState.clientes.isEmpty()) "Aún no hay clientes. Toca + para crear el primero."
                        else "Ningún cliente coincide con la búsqueda."
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.visibles, key = { it.id }) { cliente ->
                            ClienteCard(
                                cliente = cliente,
                                onClick = { onHistorial(cliente.id) },
                                onEditar = { onEditar(cliente.id) },
                                onEliminar = if (uiState.esAdmin) ({ onPedirEliminar(cliente) }) else null
                            )
                        }
                    }
                }
            }
        }
    }
}
