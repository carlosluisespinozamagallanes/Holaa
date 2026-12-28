package com.servicioelectricista.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.servicioelectricista.app.data.local.entity.ServicioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ServicioDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(servicio: ServicioEntity): Long

    @Update
    suspend fun update(servicio: ServicioEntity)

    @Query("DELETE FROM servicio WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("SELECT * FROM servicio WHERE activo = 1 ORDER BY nombre ASC")
    fun getActivos(): Flow<List<ServicioEntity>>

    @Query("SELECT * FROM servicio ORDER BY nombre ASC")
    fun getAll(): Flow<List<ServicioEntity>>

    @Query("SELECT * FROM servicio WHERE id = :id")
    suspend fun getById(id: Int): ServicioEntity?
}
