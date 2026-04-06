package ru.bershed332.android.kursach.core.data.dto

import com.google.gson.annotations.SerializedName
import ru.bershed332.android.kursach.core.data.dto.innerdto.AreaInVacancyResponseDto
import ru.bershed332.android.kursach.core.data.dto.innerdto.EmployerDto
import ru.bershed332.android.kursach.core.data.dto.innerdto.SalaryDto

data class VacancySearchDto(
    val id: String,
    val name: String,
    @SerializedName("salary")
    val salaryDto: SalaryDto?,
    @SerializedName("employer")
    val employerDto: EmployerDto,
    val area: AreaInVacancyResponseDto
)
