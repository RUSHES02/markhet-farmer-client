package com.example.markhetfarmerclient.authentication.presentation.state

import com.example.markhetfarmerclient.authentication.domain.modal.StreamToken

data class GetStreamTokenState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: StreamToken? = StreamToken(),
)
