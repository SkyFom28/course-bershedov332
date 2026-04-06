package ru.bershed332.android.kursach.core.domain.api

import kotlinx.coroutines.flow.Flow
import ru.bershed332.android.kursach.util.Resource

interface SearchRepo<T> {

    fun search(text: String, page: Int): Flow<Resource<T>>
}
