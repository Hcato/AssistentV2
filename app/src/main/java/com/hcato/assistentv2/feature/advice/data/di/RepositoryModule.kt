package com.hcato.assistentv2.feature.advice.data.di

import com.hcato.assistentv2.feature.advice.data.repositories.AdviceRepositoryImpl
import com.hcato.assistentv2.feature.advice.domain.repositories.AdviceRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindAdviceRepository(
        adviceRepositoryImpl: AdviceRepositoryImpl
    ): AdviceRepository
}