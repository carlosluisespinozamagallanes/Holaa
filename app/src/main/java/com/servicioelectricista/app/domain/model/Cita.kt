package com.servicioelectricista.app.domain.model

data class Cita(
    val id: Int = 0,
    val clienteId: Int,
    val servicioId: Int,
    val fechaHora: Long,
    val estado: String,
    val monto: Double,
    val direccionServicio: String,
    val notas: String?,
    val fechaCreacion: Long
)

data class CitaConDetalle(
    val cita: Cita,
    val clienteNombre: String,
    val clienteTelefono: String,
    val clienteDireccion: String,
    val servicioNombre: String,
    val servicioPrecio: Double
)
