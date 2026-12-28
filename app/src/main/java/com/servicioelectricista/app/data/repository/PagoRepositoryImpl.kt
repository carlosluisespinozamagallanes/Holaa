package com.servicioelectricista.app.data.repository

import com.servicioelectricista.app.data.local.dao.PagoDao
import com.servicioelectricista.app.domain.model.Pago
import com.servicioelectricista.app.domain.repository.PagoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PagoRepositoryImpl @Inject constructor(
    private val dao: PagoDao
) : PagoRepository {

    override suspend fun insert(pago: Pago): Long =
        dao.insert(toEntity(pago))

    override suspend fun getByCita(citaId: Int): List<Pago> =
        dao.getByCita(citaId).map { toDomain(it) }

    override suspend fun totalIngresos(): Double = dao.totalIngresos() ?: 0.0

    override fun totalIngresosFlow(): Flow<Double> =
        dao.totalIngresosFlow().map { it ?: 0.0 }

    private fun toEntity(p: Pago) =
        com.servicioelectricista.app.data.local.entity.PagoEntity(
            id = p.id,
            citaId = p.citaId,
            monto = p.monto,
            fecha = p.fecha,
            metodo = p.metodo,
            estado = p.estado
        )

    private fun toDomain(p: com.servicioelectricista.app.data.local.entity.PagoEntity) = Pago(
        id = p.id,
        citaId = p.citaId,
        monto = p.monto,
        fecha = p.fecha,
        metodo = p.metodo,
        estado = p.estado
    )
}
