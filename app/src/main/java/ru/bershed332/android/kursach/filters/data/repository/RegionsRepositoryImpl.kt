package ru.bershed332.android.kursach.filters.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.bershed332.android.kursach.core.data.network.NetworkClient
import ru.bershed332.android.kursach.core.data.network.RetrofitNetworkClient
import ru.bershed332.android.kursach.core.domain.api.GetDataByIdRepo
import ru.bershed332.android.kursach.core.domain.api.GetDataRepo
import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.filters.data.dto.AllAreasRequest
import ru.bershed332.android.kursach.filters.data.dto.AllAreasResponse
import ru.bershed332.android.kursach.filters.data.dto.CountryByIdRequest
import ru.bershed332.android.kursach.filters.data.dto.CountryByIdResponse
import ru.bershed332.android.kursach.filters.data.mapper.AreaMapper
import ru.bershed332.android.kursach.filters.domain.model.Country
import ru.bershed332.android.kursach.util.Resource

class RegionsRepositoryImpl(
    private val networkClient: NetworkClient
) : GetDataByIdRepo<Resource<List<Country>>>, GetDataRepo<Resource<List<Country>>> {
    override fun getById(id: String): Flow<Resource<List<Country>>?> = flow {
        val response = networkClient.doRequest(CountryByIdRequest(id))
        when (response.resultCode) {
            RetrofitNetworkClient.CODE_NO_INTERNET -> {
                emit(Resource.Error(ErrorType.NO_INTERNET))
            }

            RetrofitNetworkClient.CODE_SUCCESS -> {
                emit(Resource.Success(AreaMapper.map((response as CountryByIdResponse).country)))
            }

            else -> {
                emit(Resource.Error(ErrorType.SERVER_ERROR))
            }
        }
    }

    override fun get(): Flow<Resource<List<Country>>?> = flow {
        val response = networkClient.doRequest(AllAreasRequest)
        when (response.resultCode) {
            RetrofitNetworkClient.CODE_NO_INTERNET -> {
                emit(Resource.Error(ErrorType.NO_INTERNET))
            }

            RetrofitNetworkClient.CODE_SUCCESS -> {
                emit(
                    Resource.Success(
                        AreaMapper.mapList((response as AllAreasResponse).areas)
                    )
                )
            }

            else -> {
                emit(Resource.Error(ErrorType.SERVER_ERROR))
            }
        }
    }
}
