package com.example.markhetfarmerclient.bookings.domain

import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result

interface BookingsRepository {
	suspend fun updateBooking(reservationId: String, status: BookingStatus): Result<Booking, NetworkError>
	suspend fun getBookingById(cropId: String,): Result<Booking,NetworkError>
	suspend fun getBookingsByCrop(cropTypes: CropTypes): Result<List<Booking>, NetworkError>
}