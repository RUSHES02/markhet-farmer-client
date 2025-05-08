package enp.oneroot.farmerMarketplace.home.presentation.state

import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates

data class FarmsState(
	val loading: Boolean = false,
	val success: Boolean = false,
	val farm: Farm = Farm(
        coordinates = Coordinates(),
        farmId = ""
    )
)