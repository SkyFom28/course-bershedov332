package ru.bershed332.android.kursach.core.data.dto

import com.google.gson.annotations.SerializedName
import ru.bershed332.android.kursach.core.data.dto.innerdto.AddressDto
import ru.bershed332.android.kursach.core.data.dto.innerdto.ContactsDto
import ru.bershed332.android.kursach.core.data.dto.innerdto.EmployerDto
import ru.bershed332.android.kursach.core.data.dto.innerdto.SalaryDto
import ru.bershed332.android.kursach.core.data.dto.innerdto.SkillDto
import ru.bershed332.android.kursach.core.data.dto.innerdto.VacancyElementDto

data class VacancyDetailsDto(
    val id: String,
    @SerializedName("alternate_url")
    val url: String,
    val name: String,
    val area: VacancyElementDto,
    val salary: SalaryDto?,
    val experience: VacancyElementDto?,
    val schedule: VacancyElementDto,
    val contacts: ContactsDto?,
    val address: AddressDto?,
    val employer: EmployerDto?,
    val employment: VacancyElementDto?,
    @SerializedName("key_skills")
    val keySkills: List<SkillDto>?,
    val description: String
)
