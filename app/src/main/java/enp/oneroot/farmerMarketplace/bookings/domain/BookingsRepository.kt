package enp.oneroot.farmerMarketplace.bookings.domain

import enp.oneroot.farmerMarketplace.bookings.domain.modal.Booking
import enp.oneroot.farmerMarketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result

interface BookingsRepository {
	suspend fun updateBooking(reservationId: String, status: BookingStatus): Result<Booking, NetworkError>
	suspend fun getBookingById(cropId: String,): Result<Booking,NetworkError>
	suspend fun getBookingsByCrop(cropTypes: CropTypes): Result<List<Booking>, NetworkError>
}