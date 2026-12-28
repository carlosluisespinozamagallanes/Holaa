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
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel
class ServiciosViewModel @Inject constructor(
    private val servicioRepository: ServicioRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ServiciosUiState())
    val uiState: StateFlow<ServiciosUiState> = _uiState.asStateFlow()

    data class ServiciosUiState(
        val servicios: List<Servicio> = emptyList(),
        val isLoading: Boolean = false,
        val mensaje: String? = null
    )

    init {
        cargar()
    }

    fun cargar() = viewModelScope.launch {
        _uiState.value = _uiState.value.copy(isLoading = true)
        try {
            val servicios = servicioRepository.getActivos().first()
            _uiState.value = _uiState.value.copy(servicios = servicios, isLoading = false)
        } catch (e: Exception) {
            _uiState.value = _uiState.value.copy(mensaje = "Error al cargar servicios", isLoading = false)
        }
    }

    fun guardar(servicio: Servicio) = viewModelScope.launch {
        if (servicio.id == 0) {
            servicioRepository.insert(servicio)
        } else {
            servicioRepository.update(servicio)
        }
        cargar()
    }

    fun eliminar(id: Int) = viewModelScope.launch {
        servicioRepository.delete(id)
        cargar()
    }

    fun toggleActivo(servicio: Servicio) = viewModelScope.launch {
        servicioRepository.update(servicio.copy(activo = !servicio.activo))
        cargar()
    }
}
