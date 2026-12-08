package co.edu.iub.luxmotosmovil.ui.proveedores.formulario

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProveedorFormRoute(
    onAtras: () -> Unit,
    onGuardado: () -> Unit,
    viewModel: ProveedorFormViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.guardado) {
        if (uiState.guardado) onGuardado()
    }

    ProveedorFormScreen(
        uiState = uiState,
        onNombreChange = viewModel::onNombreChange,
        onContactoChange = viewModel::onContactoChange,
        onTelefonoChange = viewModel::onTelefonoChange,
        onCorreoChange = viewModel::onCorreoChange,
        onGuardar = viewModel::guardar,
        onAtras = onAtras
    )
}
