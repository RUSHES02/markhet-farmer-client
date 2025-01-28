package enp.oneroot.farmerMarketplace.home.domain

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.domain.modal.Price
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
	suspend fun getFarmerDetails(): Flow<Farmer>
	suspend fun getCropById(id: String, cropType: CropTypes): Result<SuperCrop, NetworkError>
	suspend fun getPrices(cropType: CropTypes, page: Int, limit: Int): Result<List<Price>, NetworkError>
}