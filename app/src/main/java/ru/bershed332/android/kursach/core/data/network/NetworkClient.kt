package ru.bershed332.android.kursach.core.data.network

import ru.bershed332.android.kursach.core.data.dto.responses.Response

interface NetworkClient {

    suspend fun doRequest(request: Any): Response
}
