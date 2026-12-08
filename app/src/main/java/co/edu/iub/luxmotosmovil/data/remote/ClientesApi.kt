package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.remote.dto.ClienteDto
import co.edu.iub.luxmotosmovil.data.remote.dto.CompraDto
import co.edu.iub.luxmotosmovil.data.remote.request.ClienteRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ClientesApi {
    @GET("clientes")
    suspend fun listar(): List<ClienteDto>

    @GET("clientes/{id}")
    suspend fun obtener(@Path("id") id: Int): ClienteDto

    @POST("clientes")
    suspend fun crear(@Body request: ClienteRequest)

    @PUT("clientes/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body request: ClienteRequest)

    @DELETE("clientes/{id}")
    suspend fun eliminar(@Path("id") id: Int)

    @GET("clientes/{id}/compras")
    suspend fun compras(@Path("id") id: Int): List<CompraDto>
}
