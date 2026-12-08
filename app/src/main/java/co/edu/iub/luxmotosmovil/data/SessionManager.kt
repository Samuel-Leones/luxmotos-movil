package co.edu.iub.luxmotosmovil.data

import co.edu.iub.luxmotosmovil.domain.model.Usuario
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

@Singleton
class SessionManager @Inject constructor() {

    @Volatile
    var token: String? = null
        private set

    private val _usuario = MutableStateFlow<Usuario?>(null)
    val usuario: StateFlow<Usuario?> = _usuario.asStateFlow()

    private val _expirada = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    val expirada: SharedFlow<Unit> = _expirada.asSharedFlow()

    fun iniciar(token: String, usuario: Usuario) {
        this.token = token
        _usuario.value = usuario
    }

    fun cerrar() {
        token = null
        _usuario.value = null
    }

    fun expirar() {
        cerrar()
        _expirada.tryEmit(Unit)
    }
}
