package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.remote.dto.CategoriaDto
import co.edu.iub.luxmotosmovil.data.remote.request.CategoriaRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CategoriasApi {
    @GET("categorias")
    suspend fun listar(): List<CategoriaDto>

    @GET("categorias/{id}")
    suspend fun obtener(@Path("id") id: Int): CategoriaDto

    @POST("categorias")
    suspend fun crear(@Body request: CategoriaRequest)

    @PUT("categorias/{id}")
    suspend fun actualizar(@Path("id") id: Int, @Body request: CategoriaRequest)

    @DELETE("categorias/{id}")
    suspend fun eliminar(@Path("id") id: Int)
}
