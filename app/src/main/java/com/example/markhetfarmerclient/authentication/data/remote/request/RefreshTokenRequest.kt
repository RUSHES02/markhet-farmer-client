package com.example.markhetfarmerclient.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class RefreshTokenRequest(
	val refreshToken: String
)