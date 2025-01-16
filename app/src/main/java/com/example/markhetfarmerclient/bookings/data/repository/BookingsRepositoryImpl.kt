package com.example.markhetfarmerclient.bookings.data.repository

import com.example.markhetfarmerclient.bookings.data.remote.mapper.toReservation
import com.example.markhetfarmerclient.bookings.data.remote.networking.BookingsDataSource
import com.example.markhetfarmerclient.bookings.data.remote.request.UpdateReservationRequest
import com.example.markhetfarmerclient.bookings.domain.BookingsRepository
import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.bookings.domain.modal.getBookingStatusName
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

class BookingsRepositoryImpl(
	private val bookingsDataSource: BookingsDataSource,
): BookingsRepository {
	
	override suspend fun updateBooking(reservationId: String, status: BookingStatus): Result<Booking, NetworkError> {
		val response = bookingsDataSource.updateReservation(
			id = reservationId,
			request = UpdateReservationRequest(
				status = getBookingStatusName(status)
			)
		).map { it.data.toReservation() }
		
		return response
	}
	
	override suspend fun getBookingById(
		cropId: String,
	):Result<Booking, NetworkError> {
		val response = bookingsDataSource.getBookingById(cropId).map { it.data.toReservation() }
		return response
	}
	
	override suspend fun getBookingsByCrop(cropTypes: CropTypes): Result<List<Booking>, NetworkError> {
		val response = bookingsDataSource.getReservationsByCrop(getCropName(cropTypes)).map { it.data.map { it.toReservation() } }
		return response
	}
}
