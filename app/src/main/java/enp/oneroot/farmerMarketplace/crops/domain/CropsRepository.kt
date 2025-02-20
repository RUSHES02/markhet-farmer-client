package enp.oneroot.farmerMarketplace.crops.domain

import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates

interface CropsRepository {
	
	suspend fun createFarm(
		district: String,
		taluk: String,
		village: String,
		pincode: String,
		coordinates: Coordinates,
	): Result<Farm, NetworkError>
	suspend fun getFarm(): Result<Farm, NetworkError>
	suspend fun createCrops(farmId: String, cropTypes: CropTypes): Result<Unit, NetworkError>
	suspend fun addCropLocal(superCrop: SuperCrop, farmId: String)
	suspend fun getCropList(): List<Crop>
	suspend fun getCropDetails(cropType: CropTypes, id: String): SuperCrop
	suspend fun deleteCrop(cropType: CropTypes, cropId: String): Result<Unit, NetworkError>
	suspend fun updateCrop(superCrop: SuperCrop): Result<Unit, NetworkError>
	suspend fun createHarvestHistory(crop: CropTypes, cropId: String, rth : Boolean): Result<Unit, NetworkError>
	suspend fun updateCropLocal(superCrop: SuperCrop)
	suspend fun updateCropsInUser(crops: List<String>, id: String)
}