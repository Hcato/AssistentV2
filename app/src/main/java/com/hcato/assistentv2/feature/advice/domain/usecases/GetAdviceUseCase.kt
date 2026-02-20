package com.hcato.assistentv2.feature.advice.domain.usecases

import com.hcato.assistentv2.feature.advice.domain.entities.Advice
import com.hcato.assistentv2.feature.advice.domain.repositories.AdviceRepository
import javax.inject.Inject

class GetAdviceUseCase @Inject constructor(
    private val repository: AdviceRepository
){
    suspend operator fun invoke(): Advice {
        return repository.getAdvice()
    }
}