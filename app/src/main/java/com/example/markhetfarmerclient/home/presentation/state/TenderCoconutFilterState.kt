package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.home.domain.modal.FilterCategory
import com.example.markhetfarmerclient.home.presentation.modals.FilterTagUi

data class TenderCoconutFilterState(
	override val harvested: FilterTagUi = FilterTagUi(
		name = "Ready to Harvest",
		category = FilterCategory.HARVEST,
		isSelected = false
	),
	override val verified: FilterTagUi = FilterTagUi(
		name = "Verified Farmer",
		category = FilterCategory.VERIFIED,
		isSelected = false
	),
	override val districts: List<FilterTagUi> = emptyList(),
	override val taluks: List<FilterTagUi> = emptyList(),
	override val varieties: List<FilterTagUi> = emptyList(),
): FiltersState()
