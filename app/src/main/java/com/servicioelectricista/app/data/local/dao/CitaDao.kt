package com.servicioelectricista.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.servicioelectricista.app.data.local.entity.CitaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CitaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cita: CitaEntity): Long

    @Update
    suspend fun update(cita: CitaEntity)

    @Query("DELETE FROM cita WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("SELECT * FROM cita ORDER BY fechaHora DESC")
    fun getAll(): Flow<List<CitaEntity>>

    @Query("SELECT * FROM cita WHERE estado = :estado ORDER BY fechaHora ASC")
    fun getByEstado(estado: String): Flow<List<CitaEntity>>

    @Query("SELECT * FROM cita WHERE id = :id")
    suspend fun getById(id: Int): CitaEntity?

    @Query("SELECT * FROM cita ORDER BY fechaHora DESC")
    fun getConDetalles(): Flow<List<CitaConDetalleRoom>>
}
