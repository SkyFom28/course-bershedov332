package ru.bershed332.android.kursach.core.data.dto.innerdto

import com.google.gson.annotations.SerializedName

data class AreaInVacancyResponseDto(
    @SerializedName("id")
    val areaId: String,
    @SerializedName("name")
    val areaName: String
)
