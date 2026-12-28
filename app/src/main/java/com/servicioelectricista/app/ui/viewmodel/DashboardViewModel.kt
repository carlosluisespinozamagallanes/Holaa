package com.servicioelectricista.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.servicioelectricista.app.domain.model.CitaConDetalle
import com.servicioelectricista.app.domain.repository.CitaRepository
import com.servicioelectricista.app.domain.repository.PagoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import dagger.hilt.android.lifecycle.HiltViewModel

// Regla: java.text.SimpleDateFormat con java.util.Locale.
@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val citaRepository: CitaRepository,
    private val pagoRepository: PagoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    data class DashboardUiState(
        val citasHoy: List<CitaConDetalle> = emptyList(),
        val citasPendientes: Int = 0,
        val ingresosMes: Double = 0.0,
        val totalCitas: Int = 0,
        val isLoading: Boolean = false
    )

    init {
        viewModelScope.launch {
            val citasFlow = citaRepository.getConDetalles()
            val ingresosFlow = pagoRepository.totalIngresosFlow()
            combine(citasFlow, ingresosFlow) { citas, ingresos ->
                val hoy = inicioDelDia(System.currentTimeMillis())
                val citasHoy = citas.filter {
                    it.cita.fechaHora >= hoy && it.cita.fechaHora < hoy + 86400000
                }
                val pendientes = citas.count {
                    it.cita.estado == "PENDIENTE" || it.cita.estado == "ACEPTADA"
                }
                DashboardUiState(
                    citasHoy = citasHoy,
                    citasPendientes = pendientes,
                    ingresosMes = ingresos,
                    totalCitas = citas.size
                )
            }
                .stateIn(
                    scope = viewModelScope,
                    started = SharingStarted.WhileSubscribed(5000),
                    initialValue = DashboardUiState()
                )
                .collect { _uiState.value = it }
        }
    }

    fun formatearFecha(millis: Long): String =
        SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(millis))

    private fun inicioDelDia(millis: Long): Long {
        val cal = Calendar.getInstance()
        cal.timeInMillis = millis
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }
}
