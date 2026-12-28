package com.servicioelectricista.app.di

import com.servicioelectricista.app.data.repository.ClienteRepositoryImpl
import com.servicioelectricista.app.data.repository.CitaRepositoryImpl
import com.servicioelectricista.app.data.repository.ElectricistaRepositoryImpl
import com.servicioelectricista.app.data.repository.PagoRepositoryImpl
import com.servicioelectricista.app.data.repository.ServicioRepositoryImpl
import com.servicioelectricista.app.domain.repository.ClienteRepository
import com.servicioelectricista.app.domain.repository.CitaRepository
import com.servicioelectricista.app.domain.repository.ElectricistaRepository
import com.servicioelectricista.app.domain.repository.PagoRepository
import com.servicioelectricista.app.domain.repository.ServicioRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideElectricistaRepository(
        impl: ElectricistaRepositoryImpl
    ): ElectricistaRepository = impl

    @Provides
    @Singleton
    fun provideServicioRepository(
        impl: ServicioRepositoryImpl
    ): ServicioRepository = impl

    @Provides
    @Singleton
    fun provideClienteRepository(
        impl: ClienteRepositoryImpl
    ): ClienteRepository = impl

    @Provides
    @Singleton
    fun provideCitaRepository(
        impl: CitaRepositoryImpl
    ): CitaRepository = impl

    @Provides
    @Singleton
    fun providePagoRepository(
        impl: PagoRepositoryImpl
    ): PagoRepository = impl
}
