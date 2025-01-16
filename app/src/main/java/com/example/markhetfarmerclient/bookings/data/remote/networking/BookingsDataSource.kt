package com.example.markhetfarmerclient.bookings.data.remote.networking

import com.example.markhetfarmerclient.bookings.data.remote.dto.BookingListDto
import com.example.markhetfarmerclient.bookings.data.remote.dto.BookingResponse
import com.example.markhetfarmerclient.bookings.data.remote.request.UpdateReservationRequest
import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.setBody

class BookingsDataSource(
	private val httpClient: HttpClient,
) {
	private val TAG = "Bookings Data Source"
	
	suspend fun updateReservation(id: String, request: UpdateReservationRequest): Result<BookingResponse, NetworkError> {
		return safeCall<BookingResponse> {
			httpClient.patch(
				urlString = constructUrl("/reservations/${id}/status")
			) {
				setBody(request)
				headers{
					append("Accept-Language", "en")
				}
			}
		}
	}
	
	suspend fun getBookingById(id: String): Result<BookingResponse, NetworkError> {
		return safeCall<BookingResponse> {
			httpClient.get(
				urlString = constructUrl("/reservations/${id}")
			){
				headers{
					append("Accept-Language", "en")
				}
			}
		}
	}

	suspend fun getReservationsByCrop(cropName: String): Result<BookingListDto, NetworkError> {
		val encodedCropName = cropName.replace(" ", "%20")
		return safeCall<BookingListDto> {
			httpClient.get(
				urlString = constructUrl("/reservations/crop/${encodedCropName}")
			){
				headers{
					append("Accept-Language", "en")
				}
			}
		}
	}
}