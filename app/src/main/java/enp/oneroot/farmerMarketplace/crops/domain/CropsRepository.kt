package enp.oneroot.farmerMarketplace.crops.domain

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop

interface CropsRepository {
	suspend fun createCrops(farmId: String, cropTypes: CropTypes): Result<Unit, NetworkError>
	suspend fun addCrop(superCrop: SuperCrop, farmId: String)
	suspend fun getCropList(): List<Crop>
	suspend fun getCropDetails(cropType: CropTypes, id: String): SuperCrop
	suspend fun deleteCrop(cropType: CropTypes, cropId: String): Result<Unit, NetworkError>
	suspend fun updateCrop(superCrop: SuperCrop): Result<Unit, NetworkError>
}