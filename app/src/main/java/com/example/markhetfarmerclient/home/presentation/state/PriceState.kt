package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.home.domain.modal.Price

data class PriceState(
	val loading: Boolean = true,
	val success: Boolean = false,
	val priceList: List<Price> = emptyList()
)
