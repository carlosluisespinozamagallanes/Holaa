package com.servicioelectricista.app.domain.model

data class Pago(
    val id: Int = 0,
    val citaId: Int,
    val monto: Double,
    val fecha: Long,
    val metodo: String,
    val estado: String
)
