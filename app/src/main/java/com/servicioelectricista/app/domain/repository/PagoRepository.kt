package com.servicioelectricista.app.domain.repository

import com.servicioelectricista.app.domain.model.Pago
import kotlinx.coroutines.flow.Flow

interface PagoRepository {
    suspend fun insert(pago: Pago): Long
    suspend fun getByCita(citaId: Int): List<Pago>
    suspend fun totalIngresos(): Double
    fun totalIngresosFlow(): Flow<Double>
}
