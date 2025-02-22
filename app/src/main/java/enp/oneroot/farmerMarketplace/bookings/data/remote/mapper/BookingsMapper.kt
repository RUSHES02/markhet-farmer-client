package enp.oneroot.farmerMarketplace.bookings.data.remote.mapper

import enp.oneroot.farmerMarketplace.bookings.domain.modal.getBookingStatus
import enp.oneroot.farmerMarketplace.bookings.data.remote.dto.BookingDto
import enp.oneroot.farmerMarketplace.bookings.domain.modal.Booking
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toBanana
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toDryCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTenderCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTurmeric
import enp.oneroot.farmerMarketplace.home.data.remote.mapper.toBuyer

fun BookingDto.toReservation(): Booking{
	return Booking(
		createdAt = createdAt,
		reservationId = id,
		price = price,
		reservationDate = reservationDate ?: "",
		status = getBookingStatus(status ?: ""),
		updatedAt = updatedAt,
		buyer = user.toBuyer(),
		crop = when(crop){
			is BananaDto -> crop.toBanana()
			is DryCoconutDto -> crop.toDryCoconut()
			is TenderCoconutDto -> crop.toTenderCoconut()
			is TurmericDto -> crop.toTurmeric()
			else -> null
		},
		cropType = when(crop){
			is BananaDto -> CropTypes.BANANA
			is DryCoconutDto -> CropTypes.DRY_COCONUT
			is TenderCoconutDto -> CropTypes.TENDER_COCONUT
			is TurmericDto -> CropTypes.TURMERIC
			else -> null
		}
	)
}