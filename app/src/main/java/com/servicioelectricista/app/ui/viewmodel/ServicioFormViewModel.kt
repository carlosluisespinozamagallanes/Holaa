package com.servicioelectricista.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicioelectricista.app.domain.model.Servicio
import com.servicioelectricista.app.domain.repository.ServicioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ServicioFormViewModel @Inject constructor(
    private val servicioRepository: ServicioRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ServicioFormUiState())
    val uiState: StateFlow<ServicioFormUiState> = _uiState.asStateFlow()

    // Id del servicio que se está editando (0 = nuevo servicio).
    private var editandoId: Int = 0

    data class ServicioFormUiState(
        val nombre: String = "",
        val descripcion: String = "",
        val precioBase: String = "",
        val duracionMinutos: String = "60",
        val activo: Boolean = true,
        val isLoading: Boolean = false,
        val error: String? = null
    )

    fun cargar(servicioId: String?) = viewModelScope.launch {
        val id = servicioId?.toIntOrNull() ?: -1
        if (id <= 0) {
            editandoId = 0
            return@launch
        }
        val servicio = servicioRepository.getById(id) ?: return@launch
        editandoId = id
        _uiState.update { it.copy(
            nombre = servicio.nombre,
            descripcion = servicio.descripcion,
            precioBase = servicio.precioBase.toString(),
            duracionMinutos = servicio.duracionMinutos.toString(),
            activo = servicio.activo
        )}
    }

    fun onNombreChanged(t: String) = _uiState.update { it.copy(nombre = t) }
    fun onDescripcionChanged(t: String) = _uiState.update { it.copy(descripcion = t) }
    fun onPrecioChanged(t: String) = _uiState.update { it.copy(precioBase = t) }
    fun onDuracionChanged(t: String) = _uiState.update { it.copy(duracionMinutos = t) }
    fun onActivoChanged(a: Boolean) = _uiState.update { it.copy(activo = a) }

    fun guardar() = viewModelScope.launch {
        _uiState.update { it.copy(error = null, isLoading = true) }
        try {
            val precio = uiState.value.precioBase.toDoubleOrNull() ?: 0.0
            val duracion = uiState.value.duracionMinutos.toIntOrNull() ?: 60
            if (uiState.value.nombre.isBlank()) {
                _uiState.update { it.copy(error = "El nombre es obligatorio", isLoading = false) }
                return@launch
            }
            val servicio = Servicio(
                id = editandoId,
                nombre = uiState.value.nombre,
                descripcion = uiState.value.descripcion,
                precioBase = precio,
                duracionMinutos = duracion,
                activo = uiState.value.activo
            )
            if (editandoId > 0) {
                servicioRepository.update(servicio)
            } else {
                servicioRepository.insert(servicio)
            }
            _uiState.update { it.copy(isLoading = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(error = "Error al guardar: ${e.message}", isLoading = false) }
        }
    }
}
