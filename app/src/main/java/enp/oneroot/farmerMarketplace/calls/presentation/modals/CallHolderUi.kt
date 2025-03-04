package enp.oneroot.farmerMarketplace.calls.presentation.modals

import enp.oneroot.farmerMarketplace.calls.domain.modal.CallType
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import java.time.LocalDate

data class CallHolderUi(
	val name: String,
	val taluk: String = "",
	val distance: String = "",
	val callType: CallType,
	val timeStamp: String,
	val date: LocalDate?,
	val cropId: String,
	val cropType: CropTypes,
	val buyerId: String,
	val price: String,
	val duration: String? = null,
	val lastUpdated: String,
)