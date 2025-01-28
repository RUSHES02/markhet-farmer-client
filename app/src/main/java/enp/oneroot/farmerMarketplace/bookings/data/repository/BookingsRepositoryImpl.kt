package enp.oneroot.farmerMarketplace.bookings.data.repository

import enp.oneroot.farmerMarketplace.bookings.data.remote.mapper.toReservation
import enp.oneroot.farmerMarketplace.bookings.data.remote.networking.BookingsDataSource
import enp.oneroot.farmerMarketplace.bookings.data.remote.request.UpdateReservationRequest
import enp.oneroot.farmerMarketplace.bookings.domain.BookingsRepository
import enp.oneroot.farmerMarketplace.bookings.domain.modal.Booking
import enp.oneroot.farmerMarketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.farmerMarketplace.bookings.domain.modal.getBookingStatusName
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName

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
