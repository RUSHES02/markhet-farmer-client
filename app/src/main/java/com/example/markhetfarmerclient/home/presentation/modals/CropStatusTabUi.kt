package com.example.markhetfarmerclient.home.presentation.modals

import com.example.markhetfarmerclient.home.domain.modal.CropProfileStatus
import com.example.markhetfarmerclient.home.presentation.components.StatusBarType
import com.example.markhetfarmerclient.R

var CropStatusList = mutableListOf(
	CropStatusUi(
		status = CropProfileStatus.RTH,
		heading = "STEP 1",
		subheading = "Switch On",
		barType = StatusBarType.COMPLETED,
		icon = R.drawable.ic_switch,
	),
	CropStatusUi(
		status = CropProfileStatus.FILL_FORM,
		heading = "STEP 2",
		subheading = "Fill Form",
		barType = StatusBarType.COMPLETED,
		icon = R.drawable.ic_form,
	),
	CropStatusUi(
		status = CropProfileStatus.GET_BUYERS,
		heading = "STEP 3",
		subheading = "Get Buyers",
		barType = StatusBarType.COMPLETED,
		icon = R.drawable.ic_people,
	),
)