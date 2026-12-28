package com.servicioelectricista.app.data.repository

import com.servicioelectricista.app.data.local.dao.ClienteDao
import com.servicioelectricista.app.data.local.entity.ClienteEntity
import com.servicioelectricista.app.domain.model.Cliente
import com.servicioelectricista.app.domain.repository.ClienteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ClienteRepositoryImpl @Inject constructor(
    private val dao: ClienteDao
) : ClienteRepository {

    override suspend fun insert(cliente: Cliente): Long =
        dao.insert(toEntity(cliente))

    override suspend fun update(cliente: Cliente) =
        dao.update(toEntity(cliente))

    override suspend fun delete(id: Int) = dao.delete(id)

    override suspend fun getById(id: Int): Cliente? =
        dao.getById(id)?.let { toDomain(it) }

    override fun getAll(): Flow<List<Cliente>> =
        dao.getAll().map { it.map { toDomain(it) } }

    private fun toEntity(c: Cliente) = ClienteEntity(
        id = c.id,
        nombre = c.nombre,
        telefono = c.telefono,
        email = c.email,
        direccion = c.direccion,
        fechaRegistro = c.fechaRegistro
    )

    private fun toDomain(c: ClienteEntity) = Cliente(
        id = c.id,
        nombre = c.nombre,
        telefono = c.telefono,
        email = c.email,
        direccion = c.direccion,
        fechaRegistro = c.fechaRegistro
    )
}
