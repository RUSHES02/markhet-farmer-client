package enp.oneroot.farmerMarketplace.core.data.local.mapper

import enp.oneroot.farmerMarketplace.core.data.local.entity.FarmEntity
import enp.oneroot.farmerMarketplace.core.data.local.entity.FarmerEntity
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType

fun Farmer.toFarmerEntity(): FarmerEntity{
	return FarmerEntity(
		farmerId = farmerId!!,
		district = district ?: "",
		isVerified = isVerified == true,
		language = language ?: "en",
		mobileNumber = mobileNumber ?: "",
		name = name!!,
		pincode = pincode ?: "",
		taluk = taluk ?: "",
		village = village ?: "",
		selectedCrops = crops.map { getCropName(it) },
		extraCrops = extraCrops ?: emptyList(),
		farmId = farmId!!
	)
}

fun FarmerEntity?.toFarmer(): Farmer{
	if (this == null) {
		return Farmer()
	}
	return Farmer(
		farmerId = farmerId,
		crops = selectedCrops.map { getCropType(it) },
		extraCrops = extraCrops,
		district = district,
		isVerified = isVerified,
		language = language,
		mobileNumber = mobileNumber,
		name = name,
		pincode = pincode,
		taluk = taluk,
		village = village,
		farmId = farmId
	)
}

fun Farm.toFarmEntity(): FarmEntity {
	return FarmEntity(
		farmId = farmId,
		latitude = coordinates.latitude,
		longitude = coordinates.longitude,
		district = district,
		isVerified = isVerified,
		taluk = taluk,
		village = village
	)
}

fun FarmEntity.toFarm(): Farm {
	return Farm(
		coordinates = Coordinates(
			latitude = latitude,
			longitude = longitude
		),
		district = district,
		farmId = farmId,
		isVerified = isVerified,
		taluk = taluk,
		village = village,
	)
}