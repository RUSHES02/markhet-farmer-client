package com.example.markhetfarmerclient.calls.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CallRecordResponse(
	val status: Int,
	val message: String,
	val data: List<CallDto> = emptyList()
)
