package com.servicioelectricista.app.domain.model

data class Electricista(
    val id: Int = 0,
    val nombre: String,
    val telefono: String,
    val email: String?,
    val especialidades: String,
    val zonaCobertura: String,
    val tarifaHora: Double,
    val disponible: Boolean,
    val fotoUri: String?,
    val fechaRegistro: Long
)
