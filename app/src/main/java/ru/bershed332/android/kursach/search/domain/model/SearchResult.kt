package ru.bershed332.android.kursach.search.domain.model

data class SearchResult(
    val vacancies: List<Vacancy>,
    val pages: Int,
    val found: Int
)
