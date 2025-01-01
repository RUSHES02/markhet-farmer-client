package com.example.markhetfarmerclient.authentication.presentation.state

import com.example.markhetfarmerclient.authentication.domain.modal.Auth

data class AuthenticationState (
	val loading: Boolean = false,
	val auth: Auth = Auth(),
	val state: Int = 0,
	val success: Boolean = false
)