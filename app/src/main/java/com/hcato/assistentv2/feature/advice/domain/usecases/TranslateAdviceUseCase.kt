package com.hcato.assistentv2.feature.advice.domain.usecases

import com.hcato.assistentv2.feature.advice.domain.repositories.TranslatorRepository
import java.io.Closeable
import javax.inject.Inject

class TranslateAdviceUseCase @Inject constructor(
    private val repository: TranslatorRepository
) : Closeable {
    suspend operator fun invoke(text: String): String {
        return repository.translateToSpanish(text)
    }

    override fun close() {
        if (repository is Closeable) {
            repository.close()
        }
    }
}
