package co.edu.iub.luxmotosmovil.ui.productos.lista

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProductosRoute(
    onAtras: () -> Unit,
    onNuevo: () -> Unit,
    onDetalle: (Int) -> Unit,
    viewModel: ProductosViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.cargar() }

    ProductosScreen(
        uiState = uiState,
        onBusquedaChange = viewModel::onBusquedaChange,
        onReintentar = viewModel::cargar,
        onNuevo = onNuevo,
        onDetalle = onDetalle,
        onAtras = onAtras
    )
}
