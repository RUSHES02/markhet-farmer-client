package com.example.markhetfarmerclient.calls.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class DailyPriceDto(
    val createdAt: String,
    val cropName: String,
    val cropVariety: String,
    val id: String,
    val price: Double,
    val updatedAt: String
)