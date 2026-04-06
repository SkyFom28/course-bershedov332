package ru.bershed332.android.kursach.filters.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.bershed332.android.kursach.core.data.network.NetworkClient
import ru.bershed332.android.kursach.core.data.network.RetrofitNetworkClient
import ru.bershed332.android.kursach.core.domain.api.GetDataRepo
import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.filters.data.dto.AllAreasRequest
import ru.bershed332.android.kursach.filters.data.dto.AllAreasResponse
import ru.bershed332.android.kursach.filters.data.mapper.CountryMapper
import ru.bershed332.android.kursach.filters.domain.model.Country
import ru.bershed332.android.kursach.util.Resource

class CountriesRepositoryImpl(
    private val networkClient: NetworkClient
) : GetDataRepo<Resource<List<Country>>> {
    override fun get(): Flow<Resource<List<Country>>?> = flow {
        val response = networkClient.doRequest(AllAreasRequest)
        when (response.resultCode) {
            RetrofitNetworkClient.CODE_NO_INTERNET -> {
                emit(Resource.Error(ErrorType.NO_INTERNET))
            }

            RetrofitNetworkClient.CODE_SUCCESS -> {
                emit(
                    Resource.Success(
                        CountryMapper.mapList((response as AllAreasResponse).areas).filter { it.parentId == null }
                    )
                )
            }

            else -> {
                emit(Resource.Error(ErrorType.SERVER_ERROR))
            }
        }
    }
}
