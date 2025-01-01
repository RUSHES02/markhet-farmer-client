package com.example.markhetfarmerclient.home.presentation.modals

import com.example.markhetfarmerclient.home.domain.modal.FilterCategory

data class FilterTagUi(
	val name: String,
	val category: FilterCategory = FilterCategory.OTHER,
	val isSelected: Boolean,
	val variableName: String = ""
)
