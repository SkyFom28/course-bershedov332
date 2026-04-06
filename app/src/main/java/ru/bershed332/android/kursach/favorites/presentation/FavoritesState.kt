package ru.bershed332.android.kursach.favorites.presentation

import ru.bershed332.android.kursach.search.domain.model.Vacancy

sealed interface FavoritesState {
    object Empty : FavoritesState
    object DbError : FavoritesState
    data class Content(val vacancies: List<Vacancy>) : FavoritesState
}
