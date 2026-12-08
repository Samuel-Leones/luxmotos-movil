package co.edu.iub.luxmotosmovil.ui.productos.lista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto
import co.edu.iub.luxmotosmovil.ui.components.EstadoPantalla
import co.edu.iub.luxmotosmovil.ui.components.ProductoCard
import co.edu.iub.luxmotosmovil.ui.components.SinDatos

@Composable
fun ProductosScreen(
    uiState: ProductosUiState,
    onBusquedaChange: (String) -> Unit,
    onReintentar: () -> Unit,
    onNuevo: () -> Unit,
    onDetalle: (Int) -> Unit,
    onAtras: () -> Unit
) {
    Scaffold(
        topBar = { BarraSuperior("Productos", onAtras) },
        floatingActionButton = {
            FloatingActionButton(onClick = onNuevo) {
                Icon(Icons.Default.Add, contentDescription = "Nuevo producto")
            }
        }
    ) { padding ->
        EstadoPantalla(
            cargando = uiState.cargando,
            error = uiState.error,
            tieneDatos = uiState.productos.isNotEmpty(),
            onReintentar = onReintentar,
            modifier = Modifier.padding(padding)
        ) {
            Column(Modifier.padding(padding).fillMaxSize()) {
                CampoTexto(
                    valor = uiState.busqueda,
                    onCambio = onBusquedaChange,
                    etiqueta = "Buscar por nombre, código o categoría",
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp)
                )
                if (uiState.visibles.isEmpty()) {
                    SinDatos(
                        if (uiState.productos.isEmpty()) "Aún no hay productos. Toca + para crear el primero."
                        else "Ningún producto coincide con la búsqueda."
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(uiState.visibles, key = { it.id }) { producto ->
                            ProductoCard(producto, onClick = { onDetalle(producto.id) })
                        }
                    }
                }
            }
        }
    }
}
