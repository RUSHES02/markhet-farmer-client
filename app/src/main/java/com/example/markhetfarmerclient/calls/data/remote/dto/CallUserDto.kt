package com.example.markhetfarmerclient.calls.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CallUserDto(
    val createdAt: String? = null,
    val dailyPrices: List<DailyPriceDto> = emptyList<DailyPriceDto>(),
    val id: String? = null,
    val identity: String? = null,
    val name: String? = null,
    val taluk: String? = null
)