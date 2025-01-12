package com.example.markhetfarmerclient.bookings.data.remote.mapper

import com.example.markhetfarmerclient.bookings.domain.modal.getBookingStatus
import com.example.markhetfarmerclient.bookings.data.remote.dto.BookingDto
import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.home.domain.modal.Buyer

fun BookingDto.toReservation(): Booking{
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getBookingStatus(status),
		updatedAt = updatedAt,
		buyer = Buyer(
			buyerId = "TODO()"
		),
	)
}