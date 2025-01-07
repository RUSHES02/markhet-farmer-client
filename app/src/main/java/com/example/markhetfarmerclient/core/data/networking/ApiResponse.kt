package com.example.markhetfarmerclient.core.data.networking

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
	val message: String,
	val status: Int,
	val data: T
)