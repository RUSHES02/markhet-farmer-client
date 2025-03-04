package enp.oneroot.farmerMarketplace.calls.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates

data class Call (
	val buyer: Caller = Caller(),
	val farmer: Caller = Caller(),
	val cropId: String = "",
	val distance: Double = 0.0,
	val cropType: CropTypes = CropTypes.TENDER_COCONUT,
	val farmCoords: Coordinates = Coordinates(0.0, 0.0),
	val answered: Boolean = false,
	val callId: String? = null,
	val createdAt: String? = null,
	val endStamp: String? = null,
	val id: String? = null,
	val callType: CallType = CallType.MISSED,
	val crop: SuperCrop? = null,
	val duration: Int? = null
)
