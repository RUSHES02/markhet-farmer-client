package com.example.markhetfarmerclient.calls.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetServiceNumResponse(
	val data: String,
	val message: String,
	val status: Int
)
