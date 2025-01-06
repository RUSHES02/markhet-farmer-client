package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.crops.domain.modal.Crop

data class GetCropState<crop: Crop> (
	val loading: Boolean = false,
	val success: Boolean = false,
	val crop: crop? = null
)