package com.example.markhetfarmerclient.bookings.data.remote.mapper

import com.example.markhetfarmerclient.bookings.data.remote.dto.InintBookingDto
import com.example.markhetfarmerclient.bookings.data.remote.dto.BookingDto
import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.home.data.remote.mapper.toTenderCoconut
import com.example.markhetfarmerclient.home.domain.modal.Crop
import com.example.markhetfarmerclient.bookings.domain.modal.getStatus
import com.example.markhetfarmerclient.home.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.home.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.home.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.home.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.home.data.remote.mapper.toBanana
import com.example.markhetfarmerclient.home.data.remote.mapper.toDryCoconut
import com.example.markhetfarmerclient.home.data.remote.mapper.toTurmeric

fun InintBookingDto.toReservation(): Booking<out Crop> {
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getStatus(status),
		updatedAt = updatedAt,
	)
}

fun BookingDto.toReservation(): Booking<out Crop> {
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate,
		status = getStatus(status),
		updatedAt = updatedAt,
		crop = when(crop){
			is TenderCoconutDto -> {
				crop.toTenderCoconut()
			}
			is DryCoconutDto -> {
				crop.toDryCoconut()
			}
			
			is TurmericDto -> {
				crop.toTurmeric()
			}
			is BananaDto -> {
				crop.toBanana()
			}
		}
	)
}