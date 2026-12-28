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
class PerfilViewModel @Inject constructor(
    private val electricistaRepository: ElectricistaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    data class PerfilUiState(
        val electricista: Electricista? = null,
        val nombre: String = "",
        val telefono: String = "",
        val email: String = "",
        val especialidades: String = "",
        val zonaCobertura: String = "",
        val tarifaHora: String = "",
        val disponible: Boolean = true,
        val isLoading: Boolean = false,
        val error: String? = null,
        val mensaje: String? = null
    )

    init {
        cargar()
    }

    fun cargar() = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true) }
        try {
            val e = electricistaRepository.getElectricista().first()
            if (e != null) {
                _uiState.update { it.copy(
                    electricista = e,
                    nombre = e.nombre,
                    telefono = e.telefono,
                    email = e.email.orEmpty(),
                    especialidades = e.especialidades,
                    zonaCobertura = e.zonaCobertura,
                    tarifaHora = e.tarifaHora.toString(),
                    disponible = e.disponible,
                    isLoading = false
                )}
            } else {
                _uiState.update { it.copy(isLoading = false) }
            }
        } catch (ex: Exception) {
            _uiState.update { it.copy(error = "Error al cargar perfil", isLoading = false) }
        }
    }

    fun onNombreChanged(t: String) = _uiState.update { it.copy(nombre = t) }
    fun onTelefonoChanged(t: String) = _uiState.update { it.copy(telefono = t) }
    fun onEmailChanged(t: String) = _uiState.update { it.copy(email = t) }
    fun onEspecialidadesChanged(t: String) = _uiState.update { it.copy(especialidades = t) }
    fun onZonaCoberturaChanged(t: String) = _uiState.update { it.copy(zonaCobertura = t) }
    fun onTarifaHoraChanged(t: String) = _uiState.update { it.copy(tarifaHora = t) }
    fun onDisponibleChanged(d: Boolean) = _uiState.update { it.copy(disponible = d) }

    fun guardar() = viewModelScope.launch {
        val e = uiState.value.electricista ?: return@launch
        _uiState.update { it.copy(error = null, isLoading = true) }
        try {
            val tarifa = uiState.value.tarifaHora.toDoubleOrNull() ?: e.tarifaHora
            val actualizado = e.copy(
                nombre = uiState.value.nombre,
                telefono = uiState.value.telefono,
                email = uiState.value.email.ifBlank { null },
                especialidades = uiState.value.especialidades,
                zonaCobertura = uiState.value.zonaCobertura,
                tarifaHora = tarifa,
                disponible = uiState.value.disponible
            )
            electricistaRepository.update(actualizado)
            _uiState.update { it.copy(electricista = actualizado, isLoading = false, mensaje = "Perfil guardado") }
        } catch (ex: Exception) {
            _uiState.update { it.copy(error = "Error al guardar perfil", isLoading = false) }
        }
    }
}
