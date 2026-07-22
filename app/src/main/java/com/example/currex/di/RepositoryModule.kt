package com.example.currex.di

import com.example.currex.repository.CurrexRepository
import com.example.currex.repository.CurrexRepositoryInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {
    @Provides
    fun provideRepository(
        impl: CurrexRepository
    ): CurrexRepositoryInterface {
        return impl
    }
}