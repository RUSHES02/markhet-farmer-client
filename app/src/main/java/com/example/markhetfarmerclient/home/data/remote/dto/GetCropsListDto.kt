package com.example.markhetfarmerclient.home.data.remote.dto

import com.example.markhetfarmerclient.authentication.data.remote.dto.CropDto
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class GetCropsListDto(
	val data: List<@Polymorphic CropDto> = emptyList<CropDto>(),
	val message: String? = null,
	val status: Int
)