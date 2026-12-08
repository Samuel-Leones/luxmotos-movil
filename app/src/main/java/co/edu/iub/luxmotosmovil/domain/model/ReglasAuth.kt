package co.edu.iub.luxmotosmovil.domain.model

import co.edu.iub.luxmotosmovil.domain.repository.ValidacionException

private val CORREO = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

fun validarCorreo(correo: String) {
    if (!CORREO.matches(correo.trim())) throw ValidacionException("Escribe un correo válido.")
}

fun validarCredenciales(correo: String, contrasena: String) {
    if (correo.isBlank() || contrasena.isBlank()) {
        throw ValidacionException("Escribe tu correo y tu contraseña.")
    }
    validarCorreo(correo)
}

fun validarRegistro(nombre: String, correo: String, contrasena: String, confirmar: String) {
    if (nombre.isBlank()) throw ValidacionException("El nombre es obligatorio.")
    validarCorreo(correo)
    if (contrasena.length < 6) throw ValidacionException("La contraseña debe tener mínimo 6 caracteres.")
    if (contrasena != confirmar) throw ValidacionException("Las contraseñas no coinciden.")
}
