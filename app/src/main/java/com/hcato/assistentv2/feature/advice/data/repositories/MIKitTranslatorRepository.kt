package com.hcato.assistentv2.feature.advice.data.repositories

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions
import com.hcato.assistentv2.feature.advice.domain.repositories.TranslatorRepository
import kotlinx.coroutines.tasks.await
import java.io.Closeable
import javax.inject.Inject

class MIKitTranslatorRepository @Inject constructor() : TranslatorRepository, Closeable {

    private val options = TranslatorOptions.Builder()
        .setSourceLanguage(TranslateLanguage.ENGLISH)
        .setTargetLanguage(TranslateLanguage.SPANISH)
        .build()

    private val englishSpanishTranslator = Translation.getClient(options)

    override suspend fun translateToSpanish(text: String): String {
        val conditions = DownloadConditions.Builder()
            .build()
        englishSpanishTranslator.downloadModelIfNeeded(conditions).await()
        return englishSpanishTranslator.translate(text).await()
    }

    override fun close() {
        englishSpanishTranslator.close()
    }
}
