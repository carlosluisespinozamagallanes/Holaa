package com.servicioelectricista.app.domain.model

data class Servicio(
    val id: Int = 0,
    val nombre: String,
    val descripcion: String,
    val precioBase: Double,
    val duracionMinutos: Int,
    val activo: Boolean
)
