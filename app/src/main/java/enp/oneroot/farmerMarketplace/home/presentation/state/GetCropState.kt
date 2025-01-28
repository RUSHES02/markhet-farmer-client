package enp.oneroot.farmerMarketplace.home.presentation.state

import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop

data class GetCropState (
	val loading: Boolean = true,
	val success: Boolean = false,
	val crop: SuperCrop? = null
)