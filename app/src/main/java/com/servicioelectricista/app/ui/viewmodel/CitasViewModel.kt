package com.servicioelectricista.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicioelectricista.app.domain.model.CitaConDetalle
import com.servicioelectricista.app.domain.repository.CitaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CitasViewModel @Inject constructor(
    private val citaRepository: CitaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CitasUiState())
    val uiState: StateFlow<CitasUiState> = _uiState.asStateFlow()

    data class CitasUiState(
        val citas: List<CitaConDetalle> = emptyList(),
        val filtroEstado: String = "TODAS",
        val isLoading: Boolean = false,
        val mensaje: String? = null
    )

    init {
        cargar()
    }

    fun cargar() = viewModelScope.launch {
        _uiState.update { it.copy(isLoading = true) }
        try {
            // Se obtienen todas las citas con detalle y se filtra en memoria por estado.
            val todas = citaRepository.getConDetalles().first()
            val filtradas = when (uiState.value.filtroEstado) {
                "TODAS" -> todas
                else -> todas.filter { it.cita.estado == uiState.value.filtroEstado }
            }
            _uiState.update { it.copy(citas = filtradas, isLoading = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(mensaje = "Error al cargar citas", isLoading = false) }
        }
    }

    fun cambiarFiltro(estado: String) {
        _uiState.update { it.copy(filtroEstado = estado) }
        cargar()
    }

    fun aceptarCita(id: Int) = viewModelScope.launch {
        citaRepository.getById(id)?.let { cita ->
            citaRepository.update(cita.copy(estado = "ACEPTADA"))
            cargar()
        }
    }

    fun completarCita(id: Int) = viewModelScope.launch {
        citaRepository.getById(id)?.let { cita ->
            citaRepository.update(cita.copy(estado = "COMPLETADA"))
            cargar()
        }
    }

    fun cancelarCita(id: Int) = viewModelScope.launch {
        citaRepository.getById(id)?.let { cita ->
            citaRepository.update(cita.copy(estado = "CANCELADA"))
            cargar()
        }
    }

    fun eliminarCita(id: Int) = viewModelScope.launch {
        citaRepository.delete(id)
        cargar()
    }
}
