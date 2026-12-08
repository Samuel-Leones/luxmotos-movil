package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.remote.dto.LoginResponse
import co.edu.iub.luxmotosmovil.data.remote.request.LoginRequest
import co.edu.iub.luxmotosmovil.data.remote.request.RegistroRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("autenticacion/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("autenticacion/registro")
    suspend fun registro(@Body request: RegistroRequest)
}
