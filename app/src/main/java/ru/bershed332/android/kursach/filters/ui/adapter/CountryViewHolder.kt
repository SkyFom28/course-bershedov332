package ru.bershed332.android.kursach.filters.ui.adapter

import androidx.recyclerview.widget.RecyclerView
import ru.bershed332.android.kursach.databinding.ItemCountryBinding
import ru.bershed332.android.kursach.filters.domain.model.Country

class CountryViewHolder(val binding: ItemCountryBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(country: Country) {
        binding.countryName.text = country.name
    }
}
