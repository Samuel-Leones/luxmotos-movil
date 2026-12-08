package co.edu.iub.luxmotosmovil.domain.repository

import co.edu.iub.luxmotosmovil.domain.model.Usuario

interface AuthRepository {
    suspend fun iniciarSesion(correo: String, contrasena: String): Usuario
    suspend fun registrar(nombre: String, correo: String, contrasena: String)
    fun cerrarSesion()
}
