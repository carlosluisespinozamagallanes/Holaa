package com.servicioelectricista.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "electricista")
data class ElectricistaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val email: String?,
    val especialidades: String, // lista separada por comas
    val zonaCobertura: String,
    val tarifaHora: Double,
    val disponible: Boolean = true,
    val fotoUri: String?,
    val fechaRegistro: Long = System.currentTimeMillis()
)
