package ru.bershed332.android.kursach.vacancydetails.presentation

import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.search.domain.model.Vacancy

sealed interface SimilarVacanciesScreenState {
    data class Error(val message: ErrorType?) : SimilarVacanciesScreenState

    object Loading : SimilarVacanciesScreenState

    data class Content(val vacancies: List<Vacancy>) : SimilarVacanciesScreenState
}
