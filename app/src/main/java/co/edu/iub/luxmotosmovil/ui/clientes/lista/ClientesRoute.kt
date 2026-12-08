package co.edu.iub.luxmotosmovil.ui.clientes.lista

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ClientesRoute(
    onAtras: () -> Unit,
    onNuevo: () -> Unit,
    onEditar: (Int) -> Unit,
    onHistorial: (Int) -> Unit,
    viewModel: ClientesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.cargar() }

    ClientesScreen(
        uiState = uiState,
        onBusquedaChange = viewModel::onBusquedaChange,
        onReintentar = viewModel::cargar,
        onNuevo = onNuevo,
        onEditar = onEditar,
        onHistorial = onHistorial,
        onPedirEliminar = viewModel::pedirEliminar,
        onConfirmarEliminar = viewModel::confirmarEliminar,
        onCancelarEliminar = viewModel::cancelarEliminar,
        onMensajeMostrado = viewModel::mensajeMostrado,
        onAtras = onAtras
    )
}
