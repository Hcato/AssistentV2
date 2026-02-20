package com.hcato.assistentv2.feature.advice.presentation.screens

import com.hcato.assistentv2.feature.advice.domain.entities.Advice

data class AdviceUiState (
    val isLoading: Boolean = false,
    val advice: Advice? = null,
    val error: String? = null,
    val isPremium: Boolean = false,
    val isUpdatingPremium: Boolean = false
)