package ru.bershed332.android.kursach.search.presentation

import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.search.domain.model.Vacancy

sealed class SearchScreenState {

    data object Loading : SearchScreenState()
    data object Empty : SearchScreenState()
    data class Error(val error: ErrorType) : SearchScreenState()
    data class Content(val content: List<Vacancy>, val found: Int) : SearchScreenState()
    data object LoadingNextPage : SearchScreenState()
    data class LoadingNextPageError(val error: ErrorType) : SearchScreenState()
}
