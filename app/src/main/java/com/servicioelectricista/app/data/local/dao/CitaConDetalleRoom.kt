package com.servicioelectricista.app.data.local.dao

import androidx.room.Embedded
import androidx.room.Relation
import com.servicioelectricista.app.data.local.entity.CitaEntity
import com.servicioelectricista.app.data.local.entity.ClienteEntity
import com.servicioelectricista.app.data.local.entity.ServicioEntity

data class CitaConDetalleRoom(
    @Embedded val cita: CitaEntity,
    @Relation(parentColumn = "clienteId", entityColumn = "id")
    val cliente: ClienteEntity,
    @Relation(parentColumn = "servicioId", entityColumn = "id")
    val servicio: ServicioEntity
)
