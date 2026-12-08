package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.remote.dto.ProveedorDto
import co.edu.iub.luxmotosmovil.data.remote.request.ProveedorRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProveedoresApi {
    @GET("proveedores")
    suspend fun listar(): List<ProveedorDto>

    @GET("proveedores/{id}")
    suspend fun obtener(@Path("id") id: Int): ProveedorDto

    @POST("proveedores")
    suspend fun crear(@Body request: ProveedorRequest)

    @PUT("proveedores/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body request: ProveedorRequest)

    @DELETE("proveedores/{id}")
    suspend fun eliminar(@Path("id") id: Int)
}
