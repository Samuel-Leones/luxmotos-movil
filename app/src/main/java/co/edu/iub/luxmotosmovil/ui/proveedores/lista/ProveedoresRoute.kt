package co.edu.iub.luxmotosmovil.ui.proveedores.lista

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ProveedoresRoute(
    onAtras: () -> Unit,
    onNuevo: () -> Unit,
    onEditar: (Int) -> Unit,
    viewModel: ProveedoresViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.cargar() }

    ProveedoresScreen(
        uiState = uiState,
        onReintentar = viewModel::cargar,
        onNuevo = onNuevo,
        onEditar = onEditar,
        onPedirEliminar = viewModel::pedirEliminar,
        onConfirmarEliminar = viewModel::confirmarEliminar,
        onCancelarEliminar = viewModel::cancelarEliminar,
        onMensajeMostrado = viewModel::mensajeMostrado,
        onAtras = onAtras
    )
}
