package com.hcato.assistentv2.feature.advice.domain.repositories

interface TranslatorRepository {
    suspend fun translateToSpanish(text: String): String
}