package com.servicioelectricista.app.data.repository

import com.servicioelectricista.app.data.local.dao.ServicioDao
import com.servicioelectricista.app.data.local.entity.ServicioEntity
import com.servicioelectricista.app.domain.model.Servicio
import com.servicioelectricista.app.domain.repository.ServicioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ServicioRepositoryImpl @Inject constructor(
    private val dao: ServicioDao
) : ServicioRepository {

    override suspend fun insert(servicio: Servicio): Long =
        dao.insert(toEntity(servicio))

    override suspend fun update(servicio: Servicio) =
        dao.update(toEntity(servicio))

    override suspend fun delete(id: Int) = dao.delete(id)

    override suspend fun getById(id: Int): Servicio? =
        dao.getById(id)?.let { toDomain(it) }

    override fun getActivos(): Flow<List<Servicio>> =
        dao.getActivos().map { it.map { toDomain(it) } }

    override fun getAll(): Flow<List<Servicio>> =
        dao.getAll().map { it.map { toDomain(it) } }

    private fun toEntity(s: Servicio) = ServicioEntity(
        id = s.id,
        nombre = s.nombre,
        descripcion = s.descripcion,
        precioBase = s.precioBase,
        duracionMinutos = s.duracionMinutos,
        activo = s.activo
    )

    private fun toDomain(s: ServicioEntity) = Servicio(
        id = s.id,
        nombre = s.nombre,
        descripcion = s.descripcion,
        precioBase = s.precioBase,
        duracionMinutos = s.duracionMinutos,
        activo = s.activo
    )
}
