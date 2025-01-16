package com.example.markhetfarmerclient.bookings.data.remote.dto

import com.example.markhetfarmerclient.core.data.networking.CropDtoSerializer
import com.example.markhetfarmerclient.crops.data.remote.dto.CropDto
import com.example.markhetfarmerclient.home.data.remote.dto.BuyerDto
import kotlinx.serialization.Serializable

@Serializable
data class BookingDto(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String? = null,
	val status: String? = null,
	val updatedAt: String,
	val user: BuyerDto,
	val crop:  @Serializable(with = CropDtoSerializer::class) CropDto? = null
)
