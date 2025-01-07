package com.example.markhetfarmerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PinCodeResponse(
	val message: String,
	val data: List<PincodeDto>,
	val status: String
)