package com.servicioelectricista.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "servicio")
data class ServicioEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val descripcion: String,
    val precioBase: Double,
    val duracionMinutos: Int = 60,
    val activo: Boolean = true
)
