package co.edu.iub.luxmotosmovil.ui.categorias.formulario

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CategoriaFormRoute(
    onAtras: () -> Unit,
    onGuardado: () -> Unit,
    viewModel: CategoriaFormViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.guardado) {
        if (uiState.guardado) onGuardado()
    }

    CategoriaFormScreen(
        uiState = uiState,
        onNombreChange = viewModel::onNombreChange,
        onDescripcionChange = viewModel::onDescripcionChange,
        onGuardar = viewModel::guardar,
        onAtras = onAtras
    )
}
