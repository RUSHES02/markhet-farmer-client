package com.example.markhetfarmerclient.home.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class PricesDto(
    val createdAt: String,
    val cropName: String,
    val cropVariety: String,
    val id: String,
    val price: Double,
    val updatedAt: String,
    val user: BuyerDto
)