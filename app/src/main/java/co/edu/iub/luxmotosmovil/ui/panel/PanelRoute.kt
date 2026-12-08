package co.edu.iub.luxmotosmovil.ui.panel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun PanelRoute(
    onAtras: () -> Unit,
    onInventario: () -> Unit,
    viewModel: PanelViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PanelScreen(
        uiState = uiState,
        onReintentar = viewModel::cargar,
        onInventario = onInventario,
        onAtras = onAtras
    )
}
