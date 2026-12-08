package co.edu.iub.luxmotosmovil.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaClaro = lightColorScheme(
    primary = Rojo,
    onPrimary = Color.White,
    secondary = Negro,
    onSecondary = Color.White,
    tertiary = RojoOscuro
)

@Composable
fun LuxMotosMovilTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClaro,
        typography = Typography,
        content = content
    )
}
