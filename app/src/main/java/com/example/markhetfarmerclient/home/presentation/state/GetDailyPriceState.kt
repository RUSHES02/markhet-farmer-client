package com.example.markhetfarmerclient.home.presentation.state

import com.example.markhetfarmerclient.priceControl.domain.modal.PriceList

data class GetDailyPriceState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val price: PriceList = PriceList(
		priceList = emptyList(),
		message = "",
		status = 0
	)
)
