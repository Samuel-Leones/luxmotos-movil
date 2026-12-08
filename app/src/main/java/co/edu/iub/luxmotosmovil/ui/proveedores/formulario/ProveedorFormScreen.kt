package co.edu.iub.luxmotosmovil.ui.proveedores.formulario

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.KeyboardType
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto
import co.edu.iub.luxmotosmovil.ui.components.Formulario

@Composable
fun ProveedorFormScreen(
    uiState: ProveedorFormUiState,
    onNombreChange: (String) -> Unit,
    onContactoChange: (String) -> Unit,
    onTelefonoChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onGuardar: () -> Unit,
    onAtras: () -> Unit
) {
    Formulario(
        titulo = if (uiState.esEdicion) "Editar proveedor" else "Nuevo proveedor",
        onAtras = onAtras,
        cargando = uiState.cargando,
        error = uiState.error,
        guardando = uiState.guardando,
        textoBoton = "Guardar",
        onGuardar = onGuardar
    ) {
        CampoTexto(uiState.nombre, onNombreChange, "Nombre / empresa")
        CampoTexto(uiState.contacto, onContactoChange, "Persona de contacto")
        CampoTexto(uiState.telefono, onTelefonoChange, "Teléfono", teclado = KeyboardType.Phone)
        CampoTexto(uiState.correo, onCorreoChange, "Correo", teclado = KeyboardType.Email)
    }
}
