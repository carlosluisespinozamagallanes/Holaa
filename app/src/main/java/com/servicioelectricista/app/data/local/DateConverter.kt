package com.servicioelectricista.app.data.local

import androidx.room.TypeConverter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DateConverter {

    // Formato legible para mostrar en la app (regla: SimpleDateFormat + Locale).
    private val displayFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    private val dateOnlyFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    @TypeConverter
    fun fromTimestamp(value: Long?): Date? = value?.let { Date(it) }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? = date?.time

    @TypeConverter
    fun fromTimestampToDisplay(value: Long?): String? =
        value?.let { displayFormat.format(Date(it)) }

    @TypeConverter
    fun fromTimestampToDateOnly(value: Long?): String? =
        value?.let { dateOnlyFormat.format(Date(it)) }
}
