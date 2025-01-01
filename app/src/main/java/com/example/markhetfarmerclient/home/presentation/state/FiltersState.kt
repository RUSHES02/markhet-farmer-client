package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.home.domain.modal.FilterCategory
import com.example.markhetfarmerclient.home.presentation.modals.FilterTagUi

abstract class FiltersState(
	open val harvested: FilterTagUi = FilterTagUi(
		name = "Ready to Harvest",
		category = FilterCategory.HARVEST,
		isSelected = false
	),
	open val verified: FilterTagUi = FilterTagUi(
		name = "Verified farmer",
		category = FilterCategory.VERIFIED,
		isSelected = false
	),
	open val districts: List<FilterTagUi> = emptyList<FilterTagUi>(),
	open val taluks: List<FilterTagUi> = emptyList<FilterTagUi>(),
	open val varieties: List<FilterTagUi> = emptyList<FilterTagUi>()
)
