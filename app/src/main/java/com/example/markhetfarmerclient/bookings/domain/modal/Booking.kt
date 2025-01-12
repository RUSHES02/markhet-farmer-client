package com.example.markhetfarmerclient.bookings.domain.modal

import com.example.markhetbuyerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

data class Booking<crop: SuperCrop>(
	val createdAt: String,
	val reservationId: String,
	val price: Double,
	val reservationDate: String,
	val status: BookingStatus,
	val updatedAt: String,
	val crop: crop? = null
)