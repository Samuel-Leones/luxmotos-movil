package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.SessionManager
import javax.inject.Inject
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor @Inject constructor(
    private val session: SessionManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = session.token
        val peticion = if (token != null) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }
        val respuesta = chain.proceed(peticion)
        if (respuesta.code == 401 && token != null) {
            session.expirar()
        }
        return respuesta
    }
}
