package com.example.markhetfarmerclient.calls.presentation.state

import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

data class CreateCallState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Call<out SuperCrop> = Call()
)
