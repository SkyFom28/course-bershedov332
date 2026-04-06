package ru.bershed332.android.kursach.vacancydetails.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import ru.bershed332.android.kursach.core.data.dto.requests.VacancyDetailsSearchRequest
import ru.bershed332.android.kursach.core.data.dto.responses.VacancyDetailsSearchResponse
import ru.bershed332.android.kursach.core.data.network.NetworkClient
import ru.bershed332.android.kursach.core.data.network.RetrofitNetworkClient
import ru.bershed332.android.kursach.core.data.room.VacancyEntityMapper
import ru.bershed332.android.kursach.core.data.room.dao.VacancyDao
import ru.bershed332.android.kursach.core.domain.api.DeleteDataRepo
import ru.bershed332.android.kursach.core.domain.api.GetDataByIdRepo
import ru.bershed332.android.kursach.core.domain.api.SaveDataRepo
import ru.bershed332.android.kursach.core.domain.models.ErrorType
import ru.bershed332.android.kursach.vacancydetails.domain.model.VacancyDetails
import ru.bershed332.android.kursach.util.Resource

class VacancyRepositoryDb(
    private val dao: VacancyDao,
    private val networkClient: NetworkClient
) : DeleteDataRepo<String>, SaveDataRepo<VacancyDetails>, GetDataByIdRepo<Resource<VacancyDetails>> {

    override suspend fun delete(data: String) {
        dao.deleteVacancy(data)
    }

    override fun getById(id: String): Flow<Resource<VacancyDetails>?> = flow {
        val vacancyFromDb = dao.getVacancyById(id)?.let { vacancyEntity ->
            VacancyEntityMapper.map(vacancyEntity)
        }
        if (vacancyFromDb != null) {
            val response = networkClient.doRequest(VacancyDetailsSearchRequest(id))
            if (response.resultCode == RetrofitNetworkClient.CODE_SUCCESS) {
                dao.updateVacancy(
                    VacancyEntityMapper.map(
                        VacancyDetailsDtoMapper.map((response as VacancyDetailsSearchResponse).dto)
                    )
                )
                emit(
                    Resource.Success(
                        VacancyDetailsDtoMapper.map(response.dto).apply {
                            isFavoriteWrapper.isFavorite = true
                        }
                    )
                )
            } else {
                emit(Resource.Success(vacancyFromDb))
            }
        } else {
            val response = networkClient.doRequest(VacancyDetailsSearchRequest(id))
            when (response.resultCode) {
                RetrofitNetworkClient.CODE_NO_INTERNET -> emit(Resource.Error(ErrorType.NO_INTERNET))

                RetrofitNetworkClient.CODE_SUCCESS -> emit(
                    Resource.Success(VacancyDetailsDtoMapper.map((response as VacancyDetailsSearchResponse).dto))
                )

                else -> emit(Resource.Error(ErrorType.SERVER_ERROR))
            }
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun save(data: VacancyDetails?) {
        data?.run {
            dao.saveVacancy(VacancyEntityMapper.map(this))
        }
    }

}
