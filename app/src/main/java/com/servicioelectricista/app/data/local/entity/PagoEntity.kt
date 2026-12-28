package com.servicioelectricista.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "pago",
    foreignKeys = [
        ForeignKey(
            entity = CitaEntity::class,
            parentColumns = ["id"],
            childColumns = ["citaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["citaId"]), Index(value = ["fecha"])]
)
data class PagoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val citaId: Int,
    val monto: Double,
    val fecha: Long = System.currentTimeMillis(),
    val metodo: String = "EFECTIVO", // EFECTIVO, TARJETA, TRANSFERENCIA, YAPE, PLIN
    val estado: String = "COMPLETADO" // COMPLETADO, PENDIENTE, ANULADO
)
