package com.hcato.assistentv2.feature.advice.data.datasource.remote.mapper

import com.hcato.assistentv2.feature.advice.data.datasource.remote.models.AdviceDto
import com.hcato.assistentv2.feature.advice.domain.entities.Advice

fun AdviceDto.toDomain(): Advice {
    return Advice(
        id = this.id,
        advice = this.advice
    )
}