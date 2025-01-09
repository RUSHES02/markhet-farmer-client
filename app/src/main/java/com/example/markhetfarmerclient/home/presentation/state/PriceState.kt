package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.home.domain.modal.Price

data class PriceState(
	val success: Boolean = false,
	val priceList: List<Price> = emptyList(),
	val isLoading: Boolean = false,
	val error: String? = null,
	val endReached: Boolean = false,
	val page: Int = 0
)
