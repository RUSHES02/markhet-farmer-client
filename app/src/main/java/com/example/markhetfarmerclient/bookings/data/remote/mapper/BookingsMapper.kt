package com.example.markhetfarmerclient.bookings.data.remote.mapper

import com.example.markhetfarmerclient.bookings.domain.modal.getBookingStatus
import com.example.markhetfarmerclient.bookings.data.remote.dto.BookingDto
import com.example.markhetfarmerclient.bookings.domain.modal.Booking
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.data.remote.mapper.toBanana
import com.example.markhetfarmerclient.crops.data.remote.mapper.toDryCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTenderCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTurmeric
import com.example.markhetfarmerclient.home.data.remote.mapper.toBuyer

fun BookingDto.toReservation(): Booking{
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate ?: "",
		status = getBookingStatus(status ?: ""),
		updatedAt = updatedAt,
		buyer = user.toBuyer(),
		crop = when(crop!!){
			is BananaDto -> crop.toBanana()
			is DryCoconutDto -> crop.toDryCoconut()
			is TenderCoconutDto -> crop.toTenderCoconut()
			is TurmericDto -> crop.toTurmeric()
		},
		cropType = when(crop){
			is BananaDto -> CropTypes.BANANA
			is DryCoconutDto -> CropTypes.DRY_COCONUT
			is TenderCoconutDto -> CropTypes.TENDER_COCONUT
			is TurmericDto -> CropTypes.TURMERIC
		}
	)
}