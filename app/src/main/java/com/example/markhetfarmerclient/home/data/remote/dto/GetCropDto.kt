package com.example.markhetfarmerclient.home.data.remote.dto

import com.example.markhetfarmerclient.authentication.data.remote.dto.CropDto
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.Serializable

@Serializable
data class GetCropDto(
	@Polymorphic val data: CropDto,
	val message: String? = null,
	val status: Int
)