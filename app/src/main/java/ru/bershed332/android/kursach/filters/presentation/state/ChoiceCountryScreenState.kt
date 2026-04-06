package ru.bershed332.android.kursach.filters.presentation.state

import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.filters.domain.model.Country

sealed interface ChoiceCountryScreenState {
    data class Error(val message: ErrorType?) : ChoiceCountryScreenState

    object Loading : ChoiceCountryScreenState

    data class Content(val countries: List<Country>, val searchEnabled: Boolean = false) : ChoiceCountryScreenState
}
