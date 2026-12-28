package com.servicioelectricista.app.domain.model

enum class EstadoCita {
    PENDIENTE,
    ACEPTADA,
    EN_PROCESO,
    COMPLETADA,
    CANCELADA;

    companion object {
        fun fromString(valor: String?): EstadoCita =
            when (valor) {
                "ACEPTADA" -> ACEPTADA
                "EN_PROCESO" -> EN_PROCESO
                "COMPLETADA" -> COMPLETADA
                "CANCELADA" -> CANCELADA
                else -> PENDIENTE
            }

        fun toString(estado: EstadoCita): String = estado.name
    }
}
