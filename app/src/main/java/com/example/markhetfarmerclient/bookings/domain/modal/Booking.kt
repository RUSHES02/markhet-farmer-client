package com.example.markhetfarmerclient.bookings.domain.modal

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.home.domain.modal.Buyer

data class Booking(
	val createdAt: String,
	val reservationId: String,
	val price: Double,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val buyer: Buyer,
	val crop: SuperCrop,
	val cropType: CropTypes
)