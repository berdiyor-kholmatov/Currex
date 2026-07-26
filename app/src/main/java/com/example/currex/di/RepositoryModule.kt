package com.example.currex.di

import com.example.currex.repository.BankRepository
import com.example.currex.repository.BankRepositoryInterface
import com.example.currex.repository.CurrencyRepository
import com.example.currex.repository.CurrencyRepositoryInterface
import com.example.currex.repository.GoldRepository
import com.example.currex.repository.GoldRepositoryInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {
    @Provides
    fun provideCurrencyRepository(
        impl: CurrencyRepository
    ): CurrencyRepositoryInterface {
        return impl
    }

    @Provides
    fun provideBankRepository(
        impl: BankRepository
    ): BankRepositoryInterface {
        return impl
    }

    @Provides
    fun provideGoldRepository(
        impl: GoldRepository
    ): GoldRepositoryInterface {
        return impl
    }
}
