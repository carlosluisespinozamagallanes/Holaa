package com.servicioelectricista.app.di

import android.content.Context
import androidx.room.Room
import com.servicioelectricista.app.data.local.AppDatabase
import com.servicioelectricista.app.data.local.dao.CitaDao
import com.servicioelectricista.app.data.local.dao.ClienteDao
import com.servicioelectricista.app.data.local.dao.ElectricistaDao
import com.servicioelectricista.app.data.local.dao.PagoDao
import com.servicioelectricista.app.data.local.dao.ServicioDao
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        // Inicialización de Room: se construye la base de datos con
        // fallbackToDestructiveMigration() para evitar cierres al arrancar
        // ante cambios de esquema.
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "servicio_electricista_db"
        )
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideElectricistaDao(db: AppDatabase): ElectricistaDao = db.electricistaDao()

    @Provides
    @Singleton
    fun provideServicioDao(db: AppDatabase): ServicioDao = db.servicioDao()

    @Provides
    @Singleton
    fun provideClienteDao(db: AppDatabase): ClienteDao = db.clienteDao()

    @Provides
    @Singleton
    fun provideCitaDao(db: AppDatabase): CitaDao = db.citaDao()

    @Provides
    @Singleton
    fun providePagoDao(db: AppDatabase): PagoDao = db.pagoDao()
}
