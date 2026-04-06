package ru.bershed332.android.kursach.vacancydetails.presentation

import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.vacancydetails.domain.model.VacancyDetails

sealed interface VacancyDetailsScreenState {
    data class Error(val error: ErrorType?) : VacancyDetailsScreenState

    object Loading : VacancyDetailsScreenState

    data class Content(val vacancyDetails: VacancyDetails) : VacancyDetailsScreenState
}
