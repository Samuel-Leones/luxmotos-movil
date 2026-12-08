package co.edu.iub.luxmotosmovil.navigation

import androidx.lifecycle.ViewModel
import co.edu.iub.luxmotosmovil.data.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharedFlow
import javax.inject.Inject

@HiltViewModel
class SesionViewModel @Inject constructor(
    session: SessionManager
) : ViewModel() {
    val expirada: SharedFlow<Unit> = session.expirada
}
