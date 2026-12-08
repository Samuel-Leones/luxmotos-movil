package co.edu.iub.luxmotosmovil.ui.inicio

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun InicioRoute(
    onPanel: () -> Unit,
    onProductos: () -> Unit,
    onCategorias: () -> Unit,
    onProveedores: () -> Unit,
    onClientes: () -> Unit,
    onInventario: () -> Unit,
    onPerfil: () -> Unit,
    onSesionCerrada: () -> Unit,
    viewModel: InicioViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.sesionCerrada) {
        if (uiState.sesionCerrada) onSesionCerrada()
    }

    InicioScreen(
        uiState = uiState,
        onPanel = onPanel,
        onProductos = onProductos,
        onCategorias = onCategorias,
        onProveedores = onProveedores,
        onClientes = onClientes,
        onInventario = onInventario,
        onPerfil = onPerfil,
        onCerrarSesion = viewModel::cerrarSesion
    )
}
