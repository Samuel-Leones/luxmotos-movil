package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.data.remote.dto.PanelDto
import retrofit2.http.GET

interface PanelApi {
    @GET("panel/estadisticas")
    suspend fun estadisticas(): PanelDto
}
