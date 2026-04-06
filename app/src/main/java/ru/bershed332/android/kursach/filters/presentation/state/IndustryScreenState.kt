package ru.bershed332.android.kursach.filters.presentation.state

import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.filters.domain.model.Industry

sealed interface IndustryScreenState {
    data object Loading : IndustryScreenState

    data class Content(val industries: List<Industry>, val applyBtnVisible: Boolean) : IndustryScreenState

    data class Error(val error: ErrorType) : IndustryScreenState
}
