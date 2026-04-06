package ru.bershed332.android.kursach.filters.presentation.state

import ru.bershed332.android.kursach.filters.domain.model.Country

sealed interface ChoiceRegionScreenState {
    data object Error : ChoiceRegionScreenState
    data object Loading : ChoiceRegionScreenState
    data object Empty : ChoiceRegionScreenState
    data class Content(val regions: List<Country>) : ChoiceRegionScreenState
}
