package enp.oneroot.farmerMarketplace.bookings.data.remote.networking

import enp.oneroot.farmerMarketplace.bookings.data.remote.dto.BookingListDto
import enp.oneroot.farmerMarketplace.bookings.data.remote.dto.BookingResponse
import enp.oneroot.farmerMarketplace.bookings.data.remote.request.UpdateReservationRequest
import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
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