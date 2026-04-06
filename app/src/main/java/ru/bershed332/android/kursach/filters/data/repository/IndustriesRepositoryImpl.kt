package ru.bershed332.android.kursach.filters.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.bershed332.android.kursach.core.data.network.NetworkClient
import ru.bershed332.android.kursach.core.data.network.RetrofitNetworkClient
import ru.bershed332.android.kursach.core.domain.api.GetDataRepo
import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.filters.data.dto.IndustriesRequest
import ru.bershed332.android.kursach.filters.data.dto.IndustriesResponse
import ru.bershed332.android.kursach.filters.data.mapper.IndustryMapper
import ru.bershed332.android.kursach.filters.domain.model.Industry
import ru.bershed332.android.kursach.util.Resource

class IndustriesRepositoryImpl(
    private val networkClient: NetworkClient
) : GetDataRepo<Resource<List<Industry>>> {
    override fun get(): Flow<Resource<List<Industry>>?> = flow {
        val response = networkClient.doRequest(IndustriesRequest)

        when (response.resultCode) {
            RetrofitNetworkClient.CODE_NO_INTERNET -> {
                emit(Resource.Error(ErrorType.NO_INTERNET))
            }

            RetrofitNetworkClient.CODE_SUCCESS -> {
                emit(Resource.Success(
                    IndustryMapper.mapDtoToEntityList(
                        (response as IndustriesResponse).industries
                    ).sortedBy { industry ->
                        industry.name
                    }
                ))
            }

            else -> {
                emit(Resource.Error(ErrorType.SERVER_ERROR))
            }
        }
    }
}
