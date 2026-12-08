package co.edu.iub.luxmotosmovil.ui.autenticacion.perfil

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun PerfilRoute(
    onAtras: () -> Unit,
    onSesionCerrada: () -> Unit,
    viewModel: PerfilViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.sesionCerrada) {
        if (uiState.sesionCerrada) onSesionCerrada()
    }

    PerfilScreen(
        uiState = uiState,
        onCerrarSesion = viewModel::cerrarSesion,
        onAtras = onAtras
    )
}
