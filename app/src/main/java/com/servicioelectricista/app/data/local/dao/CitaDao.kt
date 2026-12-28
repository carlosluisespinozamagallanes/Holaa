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

    @Query("""
        SELECT c.*, cl.nombre AS clienteNombre, cl.telefono AS clienteTelefono,
               cl.direccion AS clienteDireccion, s.nombre AS servicioNombre, s.precioBase AS servicioPrecio
        FROM cita c
        JOIN cliente cl ON c.clienteId = cl.id
        JOIN servicio s ON c.servicioId = s.id
        ORDER BY c.fechaHora DESC
    """)
    fun getConDetalles(): Flow<List<CitaConDetalle>>

    data class CitaConDetalle(
        val cita: CitaEntity,
        val clienteNombre: String,
        val clienteTelefono: String,
        val clienteDireccion: String,
        val servicioNombre: String,
        val servicioPrecio: Double
    )
}
