package co.edu.iub.luxmotosmovil.domain.repository

import kotlin.coroutines.cancellation.CancellationException

open class LuxMotosException(mensaje: String) : Exception(mensaje)

class SinConexionException :
    LuxMotosException("No hay conexión con el servidor. Revisa tu internet e inténtalo de nuevo.")

class RespuestaInvalidaException :
    LuxMotosException("La respuesta del servidor no tiene el formato esperado.")

class ValidacionException(mensaje: String) : LuxMotosException(mensaje)

class ApiException(val codigo: Int, mensaje: String) : LuxMotosException(mensaje)

suspend fun <T> intentar(bloque: suspend () -> T): Result<T> =
    try {
        Result.success(bloque())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

fun Throwable.mensajeUsuario(): String =
    if (this is LuxMotosException) (message ?: "Ocurrió un error.") else "Ocurrió un error inesperado."
