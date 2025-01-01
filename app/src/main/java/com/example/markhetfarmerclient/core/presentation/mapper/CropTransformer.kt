package com.example.markhetfarmerclient.core.presentation.mapper

import com.example.markhetfarmerclient.core.presentation.modal.CropOverviewUi
import com.example.markhetfarmerclient.home.presentation.modals.FarmOptHolderUi
import com.example.markhetfarmerclient.home.presentation.modals.MapMarkerUi

interface CropTransformer {
	fun toCropOverviewUi(): CropOverviewUi
	fun toCropHolderUi(): FarmOptHolderUi
	fun toMapMarkerUi(): MapMarkerUi
}