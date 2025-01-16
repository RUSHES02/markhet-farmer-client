package com.example.markhetfarmerclient.crops.data.remote.dto

import com.example.markhetfarmerclient.core.data.networking.CropDtoSerializer
import kotlinx.serialization.Serializable

@Serializable
data class GetCropDto(
	val data: @Serializable(with = CropDtoSerializer::class) CropDto,
	val message: String? = null,
	val status: Int
)