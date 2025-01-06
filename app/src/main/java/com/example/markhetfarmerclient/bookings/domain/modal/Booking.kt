package com.example.markhetfarmerclient.bookings.domain.modal

import com.example.markhetfarmerclient.home.domain.modal.Crop
import com.example.markhetfarmerclient.home.domain.modal.CropProfileStatus

data class Booking<crop: Crop>(
	val createdAt: String,
	val reservationId: String,
	val price: Double,
	val reservationDate: String,
	val status: CropProfileStatus,
	val updatedAt: String,
	val crop: crop? = null
)