package ru.bershed332.android.kursach.core.data.dto.innerdto

data class ContactsDto(
    val email: String?,
    val name: String?,
    val phones: List<PhoneDto>?,
)
