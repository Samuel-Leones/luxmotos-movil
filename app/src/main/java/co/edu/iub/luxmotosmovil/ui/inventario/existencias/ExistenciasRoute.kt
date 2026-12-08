package co.edu.iub.luxmotosmovil.ui.inventario.existencias

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ExistenciasRoute(
    onAtras: () -> Unit,
    onHistorial: (Int) -> Unit,
    viewModel: ExistenciasViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.cargar() }

    ExistenciasScreen(
        uiState = uiState,
        onFiltroChange = viewModel::onFiltroChange,
        onReintentar = viewModel::cargar,
        onHistorial = onHistorial,
        onAtras = onAtras
    )
}
