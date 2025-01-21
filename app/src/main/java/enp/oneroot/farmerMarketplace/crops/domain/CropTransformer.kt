package enp.oneroot.farmerMarketplace.crops.domain

import enp.oneroot.farmerMarketplace.home.presentation.modals.CropInfoUi

interface CropTransformer {
	fun toCropInfoUi(): CropInfoUi
}