package com.example.markhetfarmerclient.calls.domain.modal

import com.example.markhetfarmerclient.calls.data.remote.dto.PriceDto

data class Caller(
	val createdAt: String = "",
	val dailyPrices: List<PriceDto> = emptyList<PriceDto>(),
	val id: String = "",
	val identity: String = "",
	val name: String? = null,
	val village: String = ""
)