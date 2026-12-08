package co.edu.iub.luxmotosmovil.ui.productos.formulario

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto
import co.edu.iub.luxmotosmovil.ui.components.Formulario
import co.edu.iub.luxmotosmovil.ui.components.Selector

@Composable
fun ProductoFormScreen(
    uiState: ProductoFormUiState,
    onCodigoChange: (String) -> Unit,
    onNombreChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onPrecioChange: (String) -> Unit,
    onStockChange: (String) -> Unit,
    onStockMinimoChange: (String) -> Unit,
    onCategoriaChange: (Int?) -> Unit,
    onProveedorChange: (Int?) -> Unit,
    onGuardar: () -> Unit,
    onAtras: () -> Unit
) {
    Formulario(
        titulo = if (uiState.esEdicion) "Editar producto" else "Nuevo producto",
        onAtras = onAtras,
        cargando = uiState.cargando,
        error = uiState.error,
        guardando = uiState.guardando,
        textoBoton = "Guardar",
        onGuardar = onGuardar
    ) {
        CampoTexto(uiState.codigo, onCodigoChange, "Código")
        CampoTexto(uiState.nombre, onNombreChange, "Nombre")
        CampoTexto(uiState.descripcion, onDescripcionChange, "Descripción", unaLinea = false)
        CampoTexto(uiState.precio, onPrecioChange, "Precio (COP)", teclado = KeyboardType.Decimal)
        if (uiState.esEdicion) {
            // El stock solo cambia con entradas y salidas, para dejar historial.
            CampoTexto(uiState.stock, {}, "Stock actual", habilitado = false)
            Text(
                "El stock se modifica desde Inventario → Registrar movimiento.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            CampoTexto(uiState.stock, onStockChange, "Stock inicial", teclado = KeyboardType.Number)
        }
        CampoTexto(uiState.stockMinimo, onStockMinimoChange, "Stock mínimo (alerta)", teclado = KeyboardType.Number)
        Selector(
            etiqueta = "Categoría",
            opciones = uiState.categorias.map { it.id to it.nombre },
            seleccionado = uiState.categoriaId,
            onElegir = onCategoriaChange
        )
        Selector(
            etiqueta = "Proveedor (opcional)",
            opciones = uiState.proveedores.map { it.id to it.nombre },
            seleccionado = uiState.proveedorId,
            onElegir = onProveedorChange,
            permitirVacio = true
        )
    }
}
