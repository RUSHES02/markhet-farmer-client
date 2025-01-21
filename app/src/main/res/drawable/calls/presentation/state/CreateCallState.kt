package com.oneroot.markhetbuyerclient.calls.presentation.state

import com.oneroot.markhetbuyerclient.calls.domain.modal.Call
import com.oneroot.markhetbuyerclient.home.domain.modal.Crop


data class CreateCallState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val data: Call<out Crop> = Call()
)
