package com.hcato.assistentv2.feature.advice.data.di

import com.hcato.assistentv2.feature.advice.data.repositories.MIKitTranslatorRepository
import com.hcato.assistentv2.feature.advice.domain.repositories.TranslatorRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class TranslateModule {

    @Binds
    abstract fun bindTranslatorRepository(
        translatorRepository: MIKitTranslatorRepository
    ): TranslatorRepository
}