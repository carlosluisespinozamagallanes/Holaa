package com.servicioelectricista.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.servicioelectricista.app.data.local.entity.ElectricistaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ElectricistaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(electricista: ElectricistaEntity): Long

    @Update
    suspend fun update(electricista: ElectricistaEntity)

    @Query("SELECT * FROM electricista LIMIT 1")
    fun getElectricista(): Flow<ElectricistaEntity?>

    @Query("SELECT * FROM electricista WHERE id = :id")
    suspend fun getById(id: Int): ElectricistaEntity?
}
