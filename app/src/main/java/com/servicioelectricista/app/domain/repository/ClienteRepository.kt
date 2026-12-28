package com.servicioelectricista.app.domain.repository

import com.servicioelectricista.app.domain.model.Cliente
import kotlinx.coroutines.flow.Flow

interface ClienteRepository {
    suspend fun insert(cliente: Cliente): Long
    suspend fun update(cliente: Cliente)
    suspend fun delete(id: Int)
    suspend fun getById(id: Int): Cliente?
    fun getAll(): Flow<List<Cliente>>
}
