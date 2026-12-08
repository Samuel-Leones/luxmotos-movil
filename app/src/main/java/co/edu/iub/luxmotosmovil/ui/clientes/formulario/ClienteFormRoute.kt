package co.edu.iub.luxmotosmovil.ui.clientes.formulario

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ClienteFormRoute(
    onAtras: () -> Unit,
    onGuardado: () -> Unit,
    viewModel: ClienteFormViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.guardado) {
        if (uiState.guardado) onGuardado()
    }

    ClienteFormScreen(
        uiState = uiState,
        onNombreChange = viewModel::onNombreChange,
        onDocumentoChange = viewModel::onDocumentoChange,
        onTelefonoChange = viewModel::onTelefonoChange,
        onCorreoChange = viewModel::onCorreoChange,
        onDireccionChange = viewModel::onDireccionChange,
        onGuardar = viewModel::guardar,
        onAtras = onAtras
    )
}
