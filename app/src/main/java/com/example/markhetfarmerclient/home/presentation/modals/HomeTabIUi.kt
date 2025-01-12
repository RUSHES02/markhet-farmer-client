package com.example.markhetfarmerclient.home.presentation.modals

import com.example.markhetfarmerclient.core.domain.CropTypes

data class HomeTabIUi(
	val cropType: CropTypes,
	val selected: Boolean,
	val isReadyToHarvest: Boolean = false
)
