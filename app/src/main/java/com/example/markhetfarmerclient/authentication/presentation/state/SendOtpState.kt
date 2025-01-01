package com.example.markhetfarmerclient.authentication.presentation.state

import com.example.markhetfarmerclient.authentication.domain.modal.SendOtp

data class SendOtpState(
	val loading: Boolean = false,
	val data: SendOtp = SendOtp(),
	val success: Boolean = false
)
