package com.example.markhetfarmerclient.calls.presentation.state

import com.example.markhetfarmerclient.calls.domain.modal.Call

data class CreateCallState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Call = Call()
)
