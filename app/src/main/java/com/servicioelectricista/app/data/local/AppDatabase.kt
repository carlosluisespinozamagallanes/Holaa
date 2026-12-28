package com.servicioelectricista.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.room.TypeConverters
import com.servicioelectricista.app.data.local.dao.ClienteDao
import com.servicioelectricista.app.data.local.dao.CitaDao
import com.servicioelectricista.app.data.local.dao.ElectricistaDao
import com.servicioelectricista.app.data.local.dao.PagoDao
import com.servicioelectricista.app.data.local.dao.ServicioDao
import com.servicioelectricista.app.data.local.entity.ClienteEntity
import com.servicioelectricista.app.data.local.entity.CitaEntity
import com.servicioelectricista.app.data.local.entity.ElectricistaEntity
import com.servicioelectricista.app.data.local.entity.PagoEntity
import com.servicioelectricista.app.data.local.entity.ServicioEntity

@Database(
    entities = [
        ElectricistaEntity::class,
        ServicioEntity::class,
        ClienteEntity::class,
        CitaEntity::class,
        PagoEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun electricistaDao(): ElectricistaDao
    abstract fun servicioDao(): ServicioDao
    abstract fun clienteDao(): ClienteDao
    abstract fun citaDao(): CitaDao
    abstract fun pagoDao(): PagoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "servicio_electricista_db"
                )
                    // Evita cierres al arrancar ante cambios de esquema: migración destructiva.
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        fun destroyInstance() {
            INSTANCE = null
        }
    }
}
