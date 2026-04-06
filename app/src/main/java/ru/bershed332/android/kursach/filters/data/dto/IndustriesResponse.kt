package ru.bershed332.android.kursach.filters.data.dto

import ru.bershed332.android.kursach.core.data.dto.responses.Response

data class IndustriesResponse(
    val industries: List<ParentIndustryDto>
) : Response()
