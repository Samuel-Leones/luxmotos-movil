package co.edu.iub.luxmotosmovil.ui.components

import java.text.NumberFormat
import java.util.Locale

private val FORMATO_PESOS: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CO")).apply {
    maximumFractionDigits = 0
}

fun pesos(valor: Double): String = FORMATO_PESOS.format(valor)
