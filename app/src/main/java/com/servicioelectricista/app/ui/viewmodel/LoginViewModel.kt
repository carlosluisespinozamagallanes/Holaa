package com.servicioelectricista.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicioelectricista.app.domain.model.Electricista
import com.servicioelectricista.app.domain.repository.ElectricistaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val electricistaRepository: ElectricistaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    data class LoginUiState(
        val nombre: String = "",
        val telefono: String = "",
        val email: String? = null,
        val especialidades: String = "",
        val zonaCobertura: String = "",
        val tarifaHora: String = "",
        val error: String? = null,
        val isLoading: Boolean = false,
        val isRegistered: Boolean = false
    )

    fun onNombreChanged(text: String) = _uiState.update { it.copy(nombre = text) }
    fun onTelefonoChanged(text: String) = _uiState.update { it.copy(telefono = text) }
    fun onEmailChanged(text: String) = _uiState.update { it.copy(email = text.ifBlank { null }) }
    fun onEspecialidadesChanged(text: String) = _uiState.update { it.copy(especialidades = text) }
    fun onZonaCoberturaChanged(text: String) = _uiState.update { it.copy(zonaCobertura = text) }
    fun onTarifaHoraChanged(text: String) = _uiState.update { it.copy(tarifaHora = text) }

    fun verificarRegistro() = viewModelScope.launch {
        val existente = electricistaRepository.getElectricista().first()
        if (existente != null) {
            _uiState.update { it.copy(isRegistered = true) }
        }
    }

    fun registrar() = viewModelScope.launch {
        _uiState.update { it.copy(error = null, isLoading = true) }
        try {
            val tarifa = uiState.value.tarifaHora.toDoubleOrNull() ?: 0.0
            val electricista = Electricista(
                nombre = uiState.value.nombre,
                telefono = uiState.value.telefono,
                email = uiState.value.email,
                especialidades = uiState.value.especialidades,
                zonaCobertura = uiState.value.zonaCobertura,
                tarifaHora = tarifa,
                disponible = true,
                fotoUri = null,
                fechaRegistro = System.currentTimeMillis()
            )
            if (electricista.nombre.isBlank() || electricista.telefono.isBlank()) {
                _uiState.update { it.copy(error = "Nombre y teléfono son obligatorios", isLoading = false) }
                return@launch
            }
            electricistaRepository.insert(electricista)
            _uiState.update { it.copy(isRegistered = true, isLoading = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(error = "No se pudo registrar: ${e.message}", isLoading = false) }
        }
    }
}
