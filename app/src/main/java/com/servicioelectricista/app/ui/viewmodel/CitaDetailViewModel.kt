package com.servicioelectricista.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicioelectricista.app.domain.model.CitaConDetalle
import com.servicioelectricista.app.domain.repository.CitaRepository
import com.servicioelectricista.app.domain.repository.PagoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel

@HiltViewModel
class CitaDetailViewModel @Inject constructor(
    private val citaRepository: CitaRepository,
    private val pagoRepository: PagoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CitaDetailUiState())
    val uiState: StateFlow<CitaDetailUiState> = _uiState.asStateFlow()

    data class CitaDetailUiState(
        val cita: CitaConDetalle? = null,
        val pagos: List<com.servicioelectricista.app.domain.model.Pago> = emptyList(),
        val montoPago: String = "",
        val metodoPago: String = "EFECTIVO",
        val isLoading: Boolean = false,
        val mensaje: String? = null
    )

    fun cargarCita(citaId: String?) = viewModelScope.launch {
        if (citaId.isNullOrBlank()) return@launch
        _uiState.update { it.copy(isLoading = true) }
        try {
            val cita = citaRepository.getById(citaId.toIntOrNull() ?: -1) ?: return@launch
            val detalle = citaRepository.getConDetalles().first().firstOrNull { it.cita.id == cita.id }
            val pagos = pagoRepository.getByCita(cita.id)
            _uiState.update { it.copy(cita = detalle, pagos = pagos, isLoading = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(mensaje = "Error al cargar la cita", isLoading = false) }
        }
    }

    fun onMontoPagoChanged(text: String) = _uiState.update { it.copy(montoPago = text) }
    fun onMetodoPagoChanged(metodo: String) = _uiState.update { it.copy(metodoPago = metodo) }

    fun registrarPago() = viewModelScope.launch {
        val cita = uiState.value.cita ?: return@launch
        val monto = uiState.value.montoPago.toDoubleOrNull() ?: return@launch
        _uiState.update { it.copy(isLoading = true) }
        try {
            val pago = com.servicioelectricista.app.domain.model.Pago(
                citaId = cita.cita.id,
                monto = monto,
                fecha = System.currentTimeMillis(),
                metodo = uiState.value.metodoPago,
                estado = "COMPLETADO"
            )
            pagoRepository.insert(pago)
            // Actualizar monto de la cita si estaba en 0
            if (cita.cita.monto == 0.0) {
                citaRepository.update(cita.cita.copy(monto = monto))
            }
            cargarCita(cita.cita.id.toString())
            _uiState.update { it.copy(mensaje = "Pago registrado", isLoading = false) }
        } catch (e: Exception) {
            _uiState.update { it.copy(mensaje = "Error al registrar pago", isLoading = false) }
        }
    }
}
