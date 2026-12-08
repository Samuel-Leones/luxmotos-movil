package co.edu.iub.luxmotosmovil.ui.inventario.historial

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun HistorialRoute(
    onAtras: () -> Unit,
    onMovimiento: (Int) -> Unit,
    viewModel: HistorialViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val id = viewModel.productoId

    LaunchedEffect(Unit) { viewModel.cargar() }

    HistorialScreen(
        uiState = uiState,
        onReintentar = viewModel::cargar,
        onMovimiento = { onMovimiento(id) },
        onAtras = onAtras
    )
}
