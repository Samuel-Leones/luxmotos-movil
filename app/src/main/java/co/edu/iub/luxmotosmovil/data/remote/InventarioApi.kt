package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.remote.dto.MovimientoDto
import co.edu.iub.luxmotosmovil.data.remote.request.MovimientoRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface InventarioApi {
    @GET("inventario/movimientos")
    suspend fun movimientos(@Query("producto_id") productoId: Int): List<MovimientoDto>

    @POST("inventario/movimientos")
    suspend fun registrar(@Body request: MovimientoRequest)
}
