package co.edu.iub.luxmotosmovil.ui.components

fun fechaCorta(texto: String): String {
    if (texto.isBlank()) return "—"
    return texto.replace("T", " ").take(16)
}
