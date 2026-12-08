package co.edu.iub.luxmotosmovil.ui.clientes.formulario

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.KeyboardType
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto
import co.edu.iub.luxmotosmovil.ui.components.Formulario

@Composable
fun ClienteFormScreen(
    uiState: ClienteFormUiState,
    onNombreChange: (String) -> Unit,
    onDocumentoChange: (String) -> Unit,
    onTelefonoChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onDireccionChange: (String) -> Unit,
    onGuardar: () -> Unit,
    onAtras: () -> Unit
) {
    Formulario(
        titulo = if (uiState.esEdicion) "Editar cliente" else "Nuevo cliente",
        onAtras = onAtras,
        cargando = uiState.cargando,
        error = uiState.error,
        guardando = uiState.guardando,
        textoBoton = "Guardar",
        onGuardar = onGuardar
    ) {
        CampoTexto(uiState.nombre, onNombreChange, "Nombre completo")
        CampoTexto(uiState.documento, onDocumentoChange, "Documento")
        CampoTexto(uiState.telefono, onTelefonoChange, "Teléfono", teclado = KeyboardType.Phone)
        CampoTexto(uiState.correo, onCorreoChange, "Correo", teclado = KeyboardType.Email)
        CampoTexto(uiState.direccion, onDireccionChange, "Dirección")
    }
}
