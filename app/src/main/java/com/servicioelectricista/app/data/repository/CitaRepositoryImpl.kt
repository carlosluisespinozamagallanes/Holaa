package com.servicioelectricista.app.data.repository

import com.servicioelectricista.app.data.local.dao.CitaDao
import com.servicioelectricista.app.data.local.entity.CitaEntity
import com.servicioelectricista.app.domain.model.Cita
import com.servicioelectricista.app.domain.model.CitaConDetalle
import com.servicioelectricista.app.domain.repository.CitaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CitaRepositoryImpl @Inject constructor(
    private val dao: CitaDao
) : CitaRepository {

    override suspend fun insert(cita: Cita): Long =
        dao.insert(toEntity(cita))

    override suspend fun update(cita: Cita) =
        dao.update(toEntity(cita))

    override suspend fun delete(id: Int) = dao.delete(id)

    override suspend fun getById(id: Int): Cita? =
        dao.getById(id)?.let { toDomain(it) }

    override fun getAll(): Flow<List<Cita>> =
        dao.getAll().map { it.map { toDomain(it) } }

    override fun getByEstado(estado: String): Flow<List<Cita>> =
        dao.getByEstado(estado).map { it.map { toDomain(it) } }

    override fun getConDetalles(): Flow<List<CitaConDetalle>> =
        dao.getConDetalles().map { it.map { toDomain(it) } }

    private fun toEntity(c: Cita) = CitaEntity(
        id = c.id,
        clienteId = c.clienteId,
        servicioId = c.servicioId,
        fechaHora = c.fechaHora,
        estado = c.estado,
        monto = c.monto,
        direccionServicio = c.direccionServicio,
        notas = c.notas,
        fechaCreacion = c.fechaCreacion
    )

    private fun toDomain(c: CitaEntity) = Cita(
        id = c.id,
        clienteId = c.clienteId,
        servicioId = c.servicioId,
        fechaHora = c.fechaHora,
        estado = c.estado,
        monto = c.monto,
        direccionServicio = c.direccionServicio,
        notas = c.notas,
        fechaCreacion = c.fechaCreacion
    )

    private fun toDomain(d: CitaDao.CitaConDetalle) = CitaConDetalle(
        cita = toDomain(d.cita),
        clienteNombre = d.clienteNombre,
        clienteTelefono = d.clienteTelefono,
        clienteDireccion = d.clienteDireccion,
        servicioNombre = d.servicioNombre,
        servicioPrecio = d.servicioPrecio
    )
}
