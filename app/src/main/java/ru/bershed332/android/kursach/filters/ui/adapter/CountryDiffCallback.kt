package ru.bershed332.android.kursach.filters.ui.adapter

import androidx.recyclerview.widget.DiffUtil
import ru.bershed332.android.kursach.filters.domain.model.Country

object CountryDiffCallback : DiffUtil.ItemCallback<Country>() {
    override fun areItemsTheSame(oldItem: Country, newItem: Country) =
        oldItem.id == newItem.id

    override fun areContentsTheSame(oldItem: Country, newItem: Country) =
        oldItem == newItem
}
