package com.example.markhetfarmerclient.authentication.domain.modal

import com.example.markhetfarmerclient.core.domain.modal.Farmer

data class Auth(
	val accessToken: String? = "",
	val message: String = "",
	val refreshToken: String? = "",
	val status: Int = 0,
	val farmer: Farmer = Farmer()
)
