package com.example.markhetfarmerclient.crops.domain

import com.example.markhetfarmerclient.home.presentation.modals.CropInfoUi

interface CropTransformer {
	fun toCropInfoUi(): CropInfoUi
}