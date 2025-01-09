package com.example.markhetfarmerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class GetPricesDto(
	val message: String,
	val status: Int,
	val data: List<PricesDto>
)