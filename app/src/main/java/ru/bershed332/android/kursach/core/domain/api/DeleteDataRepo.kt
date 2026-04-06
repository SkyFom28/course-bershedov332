package ru.bershed332.android.kursach.core.domain.api

interface DeleteDataRepo<T> {

    suspend fun delete(data: T)
}
