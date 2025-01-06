package com.example.markhetfarmerclient.home.presentation.modals

import com.example.markhetfarmerclient.home.domain.modal.CropProfileStatus
import com.example.markhetfarmerclient.home.presentation.components.StatusBarType

data class CropStatusUi(
	val status: CropProfileStatus,
	val heading: String,
	val subheading: String,
	val barType: StatusBarType,
	val icon: Int
)
