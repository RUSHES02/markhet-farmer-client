package com.example.markhetfarmerclient.calls.presentation.state

import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

data class CallRecordState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val calls: List<Call<SuperCrop>> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 1
)
