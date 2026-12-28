package com.servicioelectricista.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.servicioelectricista.app.data.local.entity.PagoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PagoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(pago: PagoEntity): Long

    @Query("SELECT * FROM pago WHERE citaId = :citaId ORDER BY fecha DESC")
    suspend fun getByCita(citaId: Int): List<PagoEntity>

    @Query("SELECT SUM(monto) FROM pago WHERE estado = 'COMPLETADO'")
    suspend fun totalIngresos(): Double?

    @Query("SELECT SUM(monto) FROM pago WHERE estado = 'COMPLETADO'")
    fun totalIngresosFlow(): Flow<Double?>
}
