package com.geral.pruebatecnica.di

import com.geral.pruebatecnica.data.repository.NamesRepositoryImpl
import com.geral.pruebatecnica.domiain.repository.INamesRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun nameRepositoryImpl(repository: NamesRepositoryImpl): INamesRepository
}