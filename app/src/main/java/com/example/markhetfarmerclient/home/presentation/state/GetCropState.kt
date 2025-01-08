package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

data class GetCropState (
	val loading: Boolean = true,
	val success: Boolean = false,
	val crop: SuperCrop? = null
)