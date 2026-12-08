package co.edu.iub.luxmotosmovil.ui.autenticacion.registro

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun RegistroRoute(
    onAtras: () -> Unit,
    onRegistrado: () -> Unit,
    viewModel: RegistroViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.registrado) {
        if (uiState.registrado) onRegistrado()
    }

    RegistroScreen(
        uiState = uiState,
        onNombreChange = viewModel::onNombreChange,
        onCorreoChange = viewModel::onCorreoChange,
        onContrasenaChange = viewModel::onContrasenaChange,
        onConfirmarChange = viewModel::onConfirmarChange,
        onRegistrar = viewModel::registrar,
        onAtras = onAtras
    )
}
