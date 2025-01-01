package com.example.markhetfarmerclient.home.presentation.modals

import com.example.markhetfarmerclient.core.presentation.modal.CropOverviewUi

data class FarmOptHolderUi(
	val readyToHarvest: Boolean = false,
	val distress: Boolean = false,
	val crop: CropOverviewUi,
	val farmerId: String,
)
