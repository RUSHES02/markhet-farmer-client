package com.example.markhetfarmerclient.authentication.data.remote.dto

import com.example.markhetfarmerclient.core.data.networking.CropDtoSerializer
import com.example.markhetfarmerclient.crops.data.remote.dto.CropDto
import kotlinx.serialization.Serializable

@Serializable
data class FarmDto(
	val coordinates: CoordinatesDto,
	val createdAt: String? = null,
	val district: String? = null,
	val id: String,
	val isVerified: Boolean? = null,
	val lastWeatherUpdateAt: String? = null,
	val taluk: String? = null,
	val updatedAt: String? = null,
	val user: FarmerDto? = null,
	val village: String? = null,
	val weather: String? = null,
	val crops: List< @Serializable(with = CropDtoSerializer::class) CropDto> = emptyList<CropDto>()
)