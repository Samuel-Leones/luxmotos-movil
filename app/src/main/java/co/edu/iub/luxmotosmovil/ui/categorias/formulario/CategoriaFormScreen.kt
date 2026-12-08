package co.edu.iub.luxmotosmovil.ui.categorias.formulario

import androidx.compose.runtime.Composable
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto
import co.edu.iub.luxmotosmovil.ui.components.Formulario

@Composable
fun CategoriaFormScreen(
    uiState: CategoriaFormUiState,
    onNombreChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onGuardar: () -> Unit,
    onAtras: () -> Unit
) {
    Formulario(
        titulo = if (uiState.esEdicion) "Editar categoría" else "Nueva categoría",
        onAtras = onAtras,
        cargando = uiState.cargando,
        error = uiState.error,
        guardando = uiState.guardando,
        textoBoton = "Guardar",
        onGuardar = onGuardar
    ) {
        CampoTexto(uiState.nombre, onNombreChange, "Nombre")
        CampoTexto(uiState.descripcion, onDescripcionChange, "Descripción", unaLinea = false)
    }
}
