package com.servicioelectricista.app.domain.repository

import com.servicioelectricista.app.domain.model.Cita
import com.servicioelectricista.app.domain.model.CitaConDetalle
import kotlinx.coroutines.flow.Flow

interface CitaRepository {
    suspend fun insert(cita: Cita): Long
    suspend fun update(cita: Cita)
    suspend fun delete(id: Int)
    suspend fun getById(id: Int): Cita?
    fun getAll(): Flow<List<Cita>>
    fun getByEstado(estado: String): Flow<List<Cita>>
    fun getConDetalles(): Flow<List<CitaConDetalle>>
}
