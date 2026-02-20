package com.hcato.assistentv2.feature.advice.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hcato.assistentv2.feature.advice.domain.usecases.GetAdviceUseCase
import com.hcato.assistentv2.feature.advice.domain.usecases.TranslateAdviceUseCase
import com.hcato.assistentv2.feature.advice.presentation.screens.AdviceUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdviceViewModel @Inject constructor(
    private val getAdviceUseCase: GetAdviceUseCase,
    private val translateAdviceUseCase: TranslateAdviceUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AdviceUiState())
    val state = _state.asStateFlow()


    init {
        loadAdvice()
    }

    fun loadAdvice() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            try {
                val advice = getAdviceUseCase()
                val translated = translateAdviceUseCase(advice.advice)

                _state.update {
                    it.copy(
                        isLoading = false,
                        advice = advice.copy(advice = translated),
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown error"
                    )
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        translateAdviceUseCase.close()
    }
}
