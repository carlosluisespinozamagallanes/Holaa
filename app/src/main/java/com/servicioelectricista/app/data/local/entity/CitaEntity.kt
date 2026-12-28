package com.servicioelectricista.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "cita",
    foreignKeys = [
        ForeignKey(
            entity = ClienteEntity::class,
            parentColumns = ["id"],
            childColumns = ["clienteId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ServicioEntity::class,
            parentColumns = ["id"],
            childColumns = ["servicioId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["clienteId"]),
        Index(value = ["servicioId"]),
        Index(value = ["estado"]),
        Index(value = ["fechaHora"])
    ]
)
data class CitaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val clienteId: Int,
    val servicioId: Int,
    val fechaHora: Long, // epoch millis
    val estado: String = "PENDIENTE", // PENDIENTE, ACEPTADA, EN_PROCESO, COMPLETADA, CANCELADA
    val monto: Double = 0.0,
    val direccionServicio: String = "",
    val notas: String? = null,
    val fechaCreacion: Long = System.currentTimeMillis()
)
