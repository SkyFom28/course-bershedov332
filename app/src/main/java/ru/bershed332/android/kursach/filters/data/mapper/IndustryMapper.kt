package ru.bershed332.android.kursach.filters.data.mapper

import ru.bershed332.android.kursach.filters.data.dto.ParentIndustryDto
import ru.bershed332.android.kursach.filters.domain.model.Industry

object IndustryMapper {
    fun mapDtoToEntityList(industriesDto: List<ParentIndustryDto>): List<Industry> {
        val industries = mutableListOf<Industry>()
        industriesDto.forEach { parentIndustry ->
            parentIndustry.subIndustries.forEach { industry ->
                industries.add(
                    Industry(
                        id = industry.id,
                        name = industry.name
                    )
                )
            }
        }
        return industries
    }
}
