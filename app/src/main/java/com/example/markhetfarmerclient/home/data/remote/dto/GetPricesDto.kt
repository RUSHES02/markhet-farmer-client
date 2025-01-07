package com.example.markhetfarmerclient.home.data.remote.dto

data class GetPricesDto(
	val message: String,
	val status: Int,
	val data: List<PricesDto>
)
