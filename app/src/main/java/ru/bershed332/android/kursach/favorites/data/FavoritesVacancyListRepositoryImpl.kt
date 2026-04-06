package ru.bershed332.android.kursach.favorites.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.bershed332.android.kursach.core.data.room.VacancyShortMapper
import ru.bershed332.android.kursach.core.data.room.dao.VacancyDao
import ru.bershed332.android.kursach.core.domain.api.GetDataRepo
import ru.bershed332.android.kursach.search.domain.model.Vacancy

class FavoritesVacancyListRepositoryImpl(
    private val vacancyDao: VacancyDao
) : GetDataRepo<List<Vacancy>> {

    override fun get(): Flow<List<Vacancy>?> =
        vacancyDao.getVacancyList().map { list ->
            list.map { item ->
                VacancyShortMapper.map(item)
            }
        }
}
