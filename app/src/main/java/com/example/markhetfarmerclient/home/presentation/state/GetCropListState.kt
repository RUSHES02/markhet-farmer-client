package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.crops.domain.modal.Crop

data class GetCropListState(
	val loading: Boolean = true,
	val success: Boolean = false,
	val cropList: List<Crop> = emptyList()
)
