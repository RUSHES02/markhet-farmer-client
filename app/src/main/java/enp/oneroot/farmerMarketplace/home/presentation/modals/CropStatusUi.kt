package enp.oneroot.farmerMarketplace.home.presentation.modals

import enp.oneroot.farmerMarketplace.home.domain.modal.CropProfileStatus
import enp.oneroot.farmerMarketplace.home.presentation.components.CropStatusBarType

data class CropStatusUi(
	val status: CropProfileStatus,
	val heading: String,
	val subheading: String,
	val barType: CropStatusBarType,
	val icon: Int
)
