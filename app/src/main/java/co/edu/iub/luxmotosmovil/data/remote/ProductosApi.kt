package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.remote.dto.ProductoDto
import co.edu.iub.luxmotosmovil.data.remote.request.ProductoRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductosApi {
    @GET("productos")
    suspend fun listar(): List<ProductoDto>

    @GET("productos/{id}")
    suspend fun obtener(@Path("id") id: Int): ProductoDto

    @POST("productos")
    suspend fun crear(@Body request: ProductoRequest)

    @PUT("productos/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body request: ProductoRequest)

    @DELETE("productos/{id}")
    suspend fun eliminar(@Path("id") id: Int)
}
