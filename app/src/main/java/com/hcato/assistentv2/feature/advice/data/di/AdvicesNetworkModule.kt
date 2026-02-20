package com.hcato.assistentv2.feature.advice.data.di

import com.hcato.assistentv2.feature.advice.data.datasource.remote.api.AdviceApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AdvicesNetworkModule {
    @Provides
    @Singleton
    fun provideJsonPlaceHolderApi(retrofit: Retrofit): AdviceApi {
        return retrofit.create(AdviceApi::class.java)
    }
}