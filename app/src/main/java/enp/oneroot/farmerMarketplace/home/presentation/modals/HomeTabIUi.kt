package enp.oneroot.farmerMarketplace.home.presentation.modals

import enp.oneroot.farmerMarketplace.core.domain.CropTypes

data class HomeTabIUi(
	val cropType: CropTypes,
	val selected: Boolean,
	val isReadyToHarvest: Boolean = false
)
