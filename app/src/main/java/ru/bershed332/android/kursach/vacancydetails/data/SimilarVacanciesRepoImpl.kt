package ru.bershed332.android.kursach.vacancydetails.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import ru.bershed332.android.kursach.core.data.dto.requests.SimilarVacanciesSearchRequest
import ru.bershed332.android.kursach.core.data.network.NetworkClient
import ru.bershed332.android.kursach.core.data.network.RetrofitNetworkClient
import ru.bershed332.android.kursach.core.domain.api.GetDataByIdRepo
import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.search.data.responses.VacancySearchResponse
import ru.bershed332.android.kursach.search.domain.model.Vacancy
import ru.bershed332.android.kursach.search.util.toVacancyInList
import ru.bershed332.android.kursach.util.Resource

class SimilarVacanciesRepoImpl(
    private val networkClient: NetworkClient
) : GetDataByIdRepo<Resource<List<Vacancy>>> {

    override fun getById(id: String): Flow<Resource<List<Vacancy>>> = flow {
        val response = networkClient.doRequest(SimilarVacanciesSearchRequest(id))
        when (response.resultCode) {
            RetrofitNetworkClient.CODE_NO_INTERNET -> emit(Resource.Error(ErrorType.NO_INTERNET))

            RetrofitNetworkClient.CODE_SUCCESS -> emit(
                Resource.Success(
                    (response as VacancySearchResponse).items.map { dto ->
                        dto.toVacancyInList()
                    }
                )
            )

            else -> emit(Resource.Error(ErrorType.SERVER_ERROR))
        }
    }.flowOn(Dispatchers.IO)
}
