package com.example.markhetfarmerclient.authentication.domain.modal

data class RefreshToken(
	val accessToken: String,
	val refreshToken: String
)