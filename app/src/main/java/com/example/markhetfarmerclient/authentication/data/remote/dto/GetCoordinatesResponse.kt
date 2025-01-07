package com.example.markhetfarmerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetCoordinatesResponse(
	val data: CoordsDto,
	val message: String,
	val status: Int
)