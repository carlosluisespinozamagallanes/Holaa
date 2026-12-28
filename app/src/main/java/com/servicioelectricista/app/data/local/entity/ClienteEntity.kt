package com.servicioelectricista.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cliente")
data class ClienteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val email: String?,
    val direccion: String,
    val fechaRegistro: Long = System.currentTimeMillis()
)
