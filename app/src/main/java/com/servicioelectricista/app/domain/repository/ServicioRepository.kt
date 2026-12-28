package com.servicioelectricista.app.domain.repository

import com.servicioelectricista.app.domain.model.Servicio
import kotlinx.coroutines.flow.Flow

interface ServicioRepository {
    suspend fun insert(servicio: Servicio): Long
    suspend fun update(servicio: Servicio)
    suspend fun delete(id: Int)
    suspend fun getById(id: Int): Servicio?
    fun getActivos(): Flow<List<Servicio>>
    fun getAll(): Flow<List<Servicio>>
}
