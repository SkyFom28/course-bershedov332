package ru.bershed332.android.kursach.core.domain.api

interface SaveDataRepo<T> {

    suspend fun save(data: T?)
}
