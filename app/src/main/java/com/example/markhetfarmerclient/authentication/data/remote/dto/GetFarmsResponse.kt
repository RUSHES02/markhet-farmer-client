package com.example.markhetfarmerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetFarmsResponse(
	val data: List<FarmDto>,
	val message: String,
	val status: Int
)
