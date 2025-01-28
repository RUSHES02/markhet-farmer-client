package enp.oneroot.farmerMarketplace.home.presentation.state

import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop

data class GetCropListState(
	val loading: Boolean = true,
	val success: Boolean = false,
	val cropList: List<Crop> = emptyList()
)
