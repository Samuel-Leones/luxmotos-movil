package co.edu.iub.luxmotosmovil.ui.categorias.lista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.domain.model.Categoria
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.CategoriaCard
import co.edu.iub.luxmotosmovil.ui.components.DialogoConfirmar
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.MostrarMensaje
import co.edu.iub.luxmotosmovil.ui.components.SinDatos

@Composable
fun CategoriasScreen(
    uiState: CategoriasUiState,
    onReintentar: () -> Unit,
    onNueva: () -> Unit,
    onEditar: (Int) -> Unit,
    onPedirEliminar: (Categoria) -> Unit,
    onConfirmarEliminar: () -> Unit,
    onCancelarEliminar: () -> Unit,
    onMensajeMostrado: () -> Unit,
    onAtras: () -> Unit
) {
    val snackbar = remember { SnackbarHostState() }
    MostrarMensaje(uiState.mensaje, snackbar, onMensajeMostrado)

    uiState.porEliminar?.let { categoria ->
        DialogoConfirmar(
            titulo = "Eliminar categoría",
            mensaje = "¿Eliminar la categoría ${categoria.nombre}?",
            onConfirmar = onConfirmarEliminar,
            onCancelar = onCancelarEliminar
        )
    }

    Scaffold(
        topBar = { BarraSuperior("Categorías", onAtras) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            FloatingActionButton(onClick = onNueva) {
                Icon(Icons.Default.Add, contentDescription = "Nueva categoría")
            }
        }
    ) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.categorias.isNotEmpty(),
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            if (uiState.categorias.isEmpty()) {
                SinDatos("Aún no hay categorías. Toca + para crear la primera.", Modifier.padding(padding))
            } else {
                LazyColumn(
                    modifier = Modifier.padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(uiState.categorias, key = { it.id }) { categoria ->
                        CategoriaCard(
                            categoria = categoria,
                            onEditar = { onEditar(categoria.id) },
                            onEliminar = if (uiState.esAdmin) ({ onPedirEliminar(categoria) }) else null
                        )
                    }
                }
            }
        }
    }
}
