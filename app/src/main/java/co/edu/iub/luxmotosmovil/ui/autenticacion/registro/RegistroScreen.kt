package co.edu.iub.luxmotosmovil.ui.autenticacion.registro

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import co.edu.iub.luxmotosmovil.ui.components.BarraSuperior
import co.edu.iub.luxmotosmovil.ui.components.CampoTexto

@Composable
fun RegistroScreen(
    uiState: RegistroUiState,
    onNombreChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onContrasenaChange: (String) -> Unit,
    onConfirmarChange: (String) -> Unit,
    onRegistrar: () -> Unit,
    onAtras: () -> Unit
) {
    Scaffold(topBar = { BarraSuperior("Crear cuenta", onAtras) }) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Las cuentas nuevas se crean con el rol Empleado.",
                style = MaterialTheme.typography.bodySmall
            )
            CampoTexto(uiState.nombre, onNombreChange, "Nombre completo")
            CampoTexto(uiState.correo, onCorreoChange, "Correo", teclado = KeyboardType.Email)
            CampoTexto(
                uiState.contrasena, onContrasenaChange, "Contraseña (mínimo 6)",
                esContrasena = true, teclado = KeyboardType.Password
            )
            CampoTexto(
                uiState.confirmar, onConfirmarChange, "Confirmar contraseña",
                esContrasena = true, teclado = KeyboardType.Password
            )
            if (uiState.error != null) {
                Text(uiState.error, color = MaterialTheme.colorScheme.error)
            }
            Button(
                onClick = onRegistrar,
                enabled = !uiState.cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (uiState.cargando) {
                    CircularProgressIndicator(strokeWidth = 2.dp, modifier = Modifier.height(20.dp))
                } else {
                    Text("Registrarme")
                }
            }
        }
    }
}
