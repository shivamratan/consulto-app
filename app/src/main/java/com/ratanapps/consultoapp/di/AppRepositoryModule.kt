package com.ratanapps.consultoapp.di

import com.ratanapps.consultoapp.data.repo.AppRepositoryImpl
import com.ratanapps.consultoapp.domain.repo.AppRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AppRepositoryModule {

    @Binds
    abstract fun bindAuthRepository(
        appRepositoryImpl: AppRepositoryImpl
    ): AppRepository

}