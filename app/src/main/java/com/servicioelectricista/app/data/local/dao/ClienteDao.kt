package com.servicioelectricista.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.servicioelectricista.app.data.local.entity.ClienteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ClienteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cliente: ClienteEntity): Long

    @Update
    suspend fun update(cliente: ClienteEntity)

    @Query("DELETE FROM cliente WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("SELECT * FROM cliente ORDER BY nombre ASC")
    fun getAll(): Flow<List<ClienteEntity>>

    @Query("SELECT * FROM cliente WHERE id = :id")
    suspend fun getById(id: Int): ClienteEntity?
}
