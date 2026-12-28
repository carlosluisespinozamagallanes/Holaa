package com.servicioelectricista.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "pago", indices = [Index(value = ["citaId"])])
data class PagoEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val citaId: Int,
    val monto: Double,
    val fecha: Long = 0,
    val metodo: String = "EFECTIVO",
    val estado: String = "COMPLETADO"
)
