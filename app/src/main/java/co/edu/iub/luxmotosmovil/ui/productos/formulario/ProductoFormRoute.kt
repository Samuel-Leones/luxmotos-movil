package co.edu.iub.luxmotosmovil.ui.productos.formulario

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProductoFormRoute(
    onAtras: () -> Unit,
    onGuardado: () -> Unit,
    viewModel: ProductoFormViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.guardado) {
        if (uiState.guardado) onGuardado()
    }

    ProductoFormScreen(
        uiState = uiState,
        onCodigoChange = viewModel::onCodigoChange,
        onNombreChange = viewModel::onNombreChange,
        onDescripcionChange = viewModel::onDescripcionChange,
        onPrecioChange = viewModel::onPrecioChange,
        onStockChange = viewModel::onStockChange,
        onStockMinimoChange = viewModel::onStockMinimoChange,
        onCategoriaChange = viewModel::onCategoriaChange,
        onProveedorChange = viewModel::onProveedorChange,
        onGuardar = viewModel::guardar,
        onAtras = onAtras
    )
}
