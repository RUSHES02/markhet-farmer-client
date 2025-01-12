package com.example.markhetfarmerclient.bookings.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class BookingDto(
	val createdAt: String,
	val id: String,
	val price: Double,
	val reservationDate: String,
	val status: String,
	val updatedAt: String,
//	@Polymorphic val crop: CropDto
)
