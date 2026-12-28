package com.servicioelectricista.app.domain.model

data class Cliente(
    val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val email: String?,
    val direccion: String,
    val fechaRegistro: Long
)
