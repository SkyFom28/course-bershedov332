package ru.bershed332.android.kursach.search.data.responses

import com.google.gson.annotations.SerializedName
import ru.bershed332.android.kursach.core.data.dto.VacancySearchDto
import ru.bershed332.android.kursach.core.data.dto.responses.Response

data class VacancySearchResponse(
    val items: List<VacancySearchDto>,
    val found: Int, // number of vacancies
    val page: Int, // current page
    val pages: Int, // number of pages
    @SerializedName("per_page")
    val perPage: Int
) : Response()
