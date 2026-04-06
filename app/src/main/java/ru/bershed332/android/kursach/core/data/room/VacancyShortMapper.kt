package ru.bershed332.android.kursach.core.data.room

import ru.bershed332.android.kursach.core.data.room.entity.VacancyShort
import ru.bershed332.android.kursach.search.domain.model.Vacancy

object VacancyShortMapper {

    fun map(vacancyShort: VacancyShort): Vacancy = Vacancy(
        id = vacancyShort.vacancyId,
        name = vacancyShort.name,
        salaryCurrency = vacancyShort.salaryCurrency,
        salaryFrom = vacancyShort.salaryFrom,
        salaryTo = vacancyShort.salaryTo,
        salaryGross = vacancyShort.salaryGross,
        employerName = vacancyShort.employerName ?: "",
        logo = vacancyShort.logoUrl ?: ""
    )
}
