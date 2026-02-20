package com.hcato.assistentv2.feature.advice.data.datasource.remote.models

data class AdviceResponse(
    val slip: AdviceDto
)
data class AdviceDto(
    val id: Int,
    val advice: String
)