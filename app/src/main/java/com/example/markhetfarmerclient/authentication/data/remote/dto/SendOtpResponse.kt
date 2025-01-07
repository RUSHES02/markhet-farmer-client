package com.example.markhetfarmerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class SendOtpResponse(
	val message: String,
	val status: Int,
	val data: SendOtpDto
)

@Serializable
data class SendOtpDto(
	val details: String
)