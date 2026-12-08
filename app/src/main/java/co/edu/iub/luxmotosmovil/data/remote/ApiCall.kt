package co.edu.iub.luxmotosmovil.data.remote

import co.edu.iub.luxmotosmovil.domain.repository.ApiException
import co.edu.iub.luxmotosmovil.domain.repository.RespuestaInvalidaException
import co.edu.iub.luxmotosmovil.domain.repository.SinConexionException
import com.google.gson.JsonParseException
import com.google.gson.JsonParser
import java.io.IOException
import retrofit2.HttpException

suspend fun <T> llamar(bloque: suspend () -> T): T {
    try {
        return bloque()
    } catch (e: HttpException) {
        throw ApiException(e.code(), mensajeDeError(e))
    } catch (e: JsonParseException) {
        throw RespuestaInvalidaException()
    } catch (e: IOException) {
        throw SinConexionException()
    }
}

private fun mensajeDeError(e: HttpException): String {
    val cuerpo = try {
        e.response()?.errorBody()?.string()
    } catch (ex: Exception) {
        null
    }
    val detalle = extraerDetalle(cuerpo)
    if (detalle != null) return detalle
    return when (e.code()) {
        401 -> "Credenciales o sesión no válidas."
        403 -> "No tienes permiso para realizar esta acción."
        404 -> "No se encontró lo que buscabas."
        422 -> "Hay datos incorrectos o incompletos."
        in 500..599 -> "El servidor tuvo un problema. Inténtalo más tarde."
        else -> "Error ${e.code()}"
    }
}

private fun extraerDetalle(cuerpo: String?): String? {
    if (cuerpo.isNullOrBlank()) return null
    try {
        val json = JsonParser.parseString(cuerpo)
        if (!json.isJsonObject) return null
        val detalle = json.asJsonObject.get("detail") ?: return null
        if (detalle.isJsonPrimitive) return detalle.asString
        if (detalle.isJsonArray) {
            val mensajes = detalle.asJsonArray.mapNotNull { item ->
                if (item.isJsonObject) item.asJsonObject.get("msg")?.asString else null
            }
            if (mensajes.isNotEmpty()) return mensajes.joinToString("\n")
        }
    } catch (ex: Exception) {
        return null
    }
    return null
}
