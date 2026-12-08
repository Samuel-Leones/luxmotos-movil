package co.edu.iub.luxmotosmovil.ui.categorias.lista

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun CategoriasRoute(
    onAtras: () -> Unit,
    onNueva: () -> Unit,
    onEditar: (Int) -> Unit,
    viewModel: CategoriasViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.cargar() }

    CategoriasScreen(
        uiState = uiState,
        onReintentar = viewModel::cargar,
        onNueva = onNueva,
        onEditar = onEditar,
        onPedirEliminar = viewModel::pedirEliminar,
        onConfirmarEliminar = viewModel::confirmarEliminar,
        onCancelarEliminar = viewModel::cancelarEliminar,
        onMensajeMostrado = viewModel::mensajeMostrado,
        onAtras = onAtras
    )
}
