package com.hcato.assistentv2.feature.advice.data.datasource.remote.api

import com.hcato.assistentv2.feature.advice.data.datasource.remote.models.AdviceResponse
import retrofit2.http.GET

interface AdviceApi {
    @GET("advice")
    suspend fun getAdvice(): AdviceResponse
}