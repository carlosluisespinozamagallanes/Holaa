package com.servicioelectricista.app.data.repository

import com.servicioelectricista.app.data.local.dao.ElectricistaDao
import com.servicioelectricista.app.data.local.entity.ElectricistaEntity
import com.servicioelectricista.app.domain.model.Electricista
import com.servicioelectricista.app.domain.repository.ElectricistaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ElectricistaRepositoryImpl @Inject constructor(
    private val dao: ElectricistaDao
) : ElectricistaRepository {

    override suspend fun insert(electricista: Electricista): Long =
        dao.insert(toEntity(electricista))

    override suspend fun update(electricista: Electricista) =
        dao.update(toEntity(electricista))

    override suspend fun getById(id: Int): Electricista? =
        dao.getById(id)?.let { toDomain(it) }

    override fun getElectricista(): Flow<Electricista?> =
        dao.getElectricista().map { it?.let { toDomain(it) } }

    private fun toEntity(e: Electricista) = ElectricistaEntity(
        id = e.id,
        nombre = e.nombre,
        telefono = e.telefono,
        email = e.email,
        especialidades = e.especialidades,
        zonaCobertura = e.zonaCobertura,
        tarifaHora = e.tarifaHora,
        disponible = e.disponible,
        fotoUri = e.fotoUri,
        fechaRegistro = e.fechaRegistro
    )

    private fun toDomain(e: ElectricistaEntity) = Electricista(
        id = e.id,
        nombre = e.nombre,
        telefono = e.telefono,
        email = e.email,
        especialidades = e.especialidades,
        zonaCobertura = e.zonaCobertura,
        tarifaHora = e.tarifaHora,
        disponible = e.disponible,
        fotoUri = e.fotoUri,
        fechaRegistro = e.fechaRegistro
    )
}
