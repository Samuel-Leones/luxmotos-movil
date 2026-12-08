package co.edu.iub.luxmotosmovil.ui.inventario.movimiento

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MovimientoRoute(
    onAtras: () -> Unit,
    onRegistrado: () -> Unit,
    viewModel: MovimientoViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.registrado) {
        if (uiState.registrado) onRegistrado()
    }

    MovimientoScreen(
        uiState = uiState,
        onTipoChange = viewModel::onTipoChange,
        onCantidadChange = viewModel::onCantidadChange,
        onMotivoChange = viewModel::onMotivoChange,
        onRegistrar = viewModel::registrar,
        onAtras = onAtras
    )
}
