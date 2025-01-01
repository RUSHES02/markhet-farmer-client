package com.example.markhetfarmerclient.authentication.domain.modal

import com.example.markhetfarmerclient.core.domain.modal.Buyer

data class Auth(
	val accessToken: String? = "",
	val message: String = "",
	val refreshToken: String? = "",
	val status: Int = 0,
	val buyer: Buyer = Buyer()
)
