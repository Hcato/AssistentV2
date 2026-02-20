package com.hcato.assistentv2.feature.advice.data.repositories

import android.util.Log
import com.hcato.assistentv2.feature.advice.data.datasource.remote.api.AdviceApi
import com.hcato.assistentv2.feature.advice.data.datasource.remote.mapper.toDomain
import com.hcato.assistentv2.feature.advice.domain.entities.Advice
import com.hcato.assistentv2.feature.advice.domain.repositories.AdviceRepository
import javax.inject.Inject

class AdviceRepositoryImpl @Inject constructor(
    private val api: AdviceApi
) : AdviceRepository {

    override suspend fun getAdvice(): Advice {
        return api.getAdvice().slip.toDomain()
    }
}