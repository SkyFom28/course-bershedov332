package ru.bershed332.android.kursach.filters.domain.model

data class Country(
    val id: String,
    val name: String,
    val parentId: String? = null
)
