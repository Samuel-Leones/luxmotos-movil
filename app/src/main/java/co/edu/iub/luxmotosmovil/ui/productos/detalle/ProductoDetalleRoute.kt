package co.edu.iub.luxmotosmovil.ui.productos.detalle

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProductoDetalleRoute(
    onAtras: () -> Unit,
    onEditar: (Int) -> Unit,
    onHistorial: (Int) -> Unit,
    onMovimiento: (Int) -> Unit,
    viewModel: ProductoDetalleViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val id = viewModel.productoId

    LaunchedEffect(Unit) { viewModel.cargar() }

    LaunchedEffect(uiState.eliminado) {
        if (uiState.eliminado) onAtras()
    }

    ProductoDetalleScreen(
        uiState = uiState,
        onReintentar = viewModel::cargar,
        onEditar = { onEditar(id) },
        onHistorial = { onHistorial(id) },
        onMovimiento = { onMovimiento(id) },
        onPedirEliminar = viewModel::pedirEliminar,
        onConfirmarEliminar = viewModel::eliminar,
        onCancelarEliminar = viewModel::cancelarEliminar,
        onMensajeMostrado = viewModel::mensajeMostrado,
        onAtras = onAtras
    )
}
