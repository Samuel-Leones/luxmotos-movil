package co.edu.iub.luxmotosmovil.data.repository

import co.edu.iub.luxmotosmovil.data.SessionManager
import co.edu.iub.luxmotosmovil.data.remote.AuthApi
import co.edu.iub.luxmotosmovil.data.remote.dto.toDomain
import co.edu.iub.luxmotosmovil.data.remote.llamar
import co.edu.iub.luxmotosmovil.data.remote.request.LoginRequest
import co.edu.iub.luxmotosmovil.data.remote.request.RegistroRequest
import co.edu.iub.luxmotosmovil.domain.model.Usuario
import co.edu.iub.luxmotosmovil.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi,
    private val session: SessionManager
) : AuthRepository {

    override suspend fun iniciarSesion(correo: String, contrasena: String): Usuario {
        val respuesta = llamar { api.login(LoginRequest(correo.trim(), contrasena)) }
        val usuario = respuesta.usuario.toDomain()
        session.iniciar(respuesta.accessToken, usuario)
        return usuario
    }

    override suspend fun registrar(nombre: String, correo: String, contrasena: String) {
        llamar { api.registro(RegistroRequest(nombre.trim(), correo.trim(), contrasena)) }
    }

    override fun cerrarSesion() {
        session.cerrar()
    }
}
