package com.servicioelectricista.app.domain.repository

import com.servicioelectricista.app.domain.model.Electricista
import kotlinx.coroutines.flow.Flow

interface ElectricistaRepository {
    suspend fun insert(electricista: Electricista): Long
    suspend fun update(electricista: Electricista)
    suspend fun getById(id: Int): Electricista?
    fun getElectricista(): Flow<Electricista?>
}
