package com.hcato.assistentv2.feature.advice.domain.repositories

import com.hcato.assistentv2.feature.advice.domain.entities.Advice

interface AdviceRepository {
    suspend fun getAdvice(): Advice
}