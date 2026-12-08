package co.edu.iub.luxmotosmovil.ui.clientes.historial

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ClienteHistorialRoute(
    onAtras: () -> Unit,
    viewModel: ClienteHistorialViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ClienteHistorialScreen(
        uiState = uiState,
        onReintentar = viewModel::cargar,
        onAtras = onAtras
    )
}
