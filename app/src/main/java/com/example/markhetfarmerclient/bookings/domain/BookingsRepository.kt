package com.example.markhetfarmerclient.bookings.domain

import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.home.domain.modal.Crop

interface BookingsRepository {
	suspend fun createBooking(cropId: String, price: Double, reservationDate: String): Result<Booking<out Crop>, NetworkError>
	suspend fun updateBooking(): Result<Booking<out Crop>, NetworkError>
	suspend fun getBookingById(cropId: String,): Result<Booking<out Crop>, NetworkError>
	suspend fun getBookingList(): Result<List<Booking<out Crop>>, NetworkError>
}