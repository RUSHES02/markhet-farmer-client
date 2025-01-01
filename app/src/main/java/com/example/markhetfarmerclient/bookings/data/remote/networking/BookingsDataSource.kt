package com.example.markhetfarmerclient.bookings.data.remote.networking

import com.example.markhetfarmerclient.bookings.data.remote.dto.BookingDto
import com.example.markhetfarmerclient.bookings.data.remote.dto.UpsertBookingDto
import com.example.markhetfarmerclient.bookings.data.remote.request.CreateReservationRequest
import com.example.markhetfarmerclient.bookings.data.remote.request.UpdateReservationRequest
import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.bookings.data.remote.dto.BookingListDto
import com.example.markhetfarmerclient.core.data.networking.cropJson
import com.example.markhetfarmerclient.core.domain.util.map
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class BookingsDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Bookings Data Source"
	
	suspend fun createReservation(request: CreateReservationRequest): Result<UpsertBookingDto, NetworkError> {
		return safeCall<UpsertBookingDto> {
			httpClient.post(
				urlString = constructUrl("/reservations")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun updateReservation(id: String, request: UpdateReservationRequest): Result<UpsertBookingDto, NetworkError> {
		return safeCall<UpsertBookingDto> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}/status")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun getBookingById(id: String): Result<BookingDto, NetworkError> {
		return safeCall<String> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}")
			)
		}.map {
			cropJson.decodeFromString(BookingDto.serializer(), it)
		}
	}

	suspend fun getTenderReservationsReservations(): Result<BookingListDto, NetworkError>{
		return safeCall<String> {
			httpClient.get(
				urlString = constructUrl("/reservations")
			)
		}.map {
			cropJson.decodeFromString(BookingListDto.serializer(), it)
		}
	}
}