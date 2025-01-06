package com.example.markhetfarmerclient.core.data.local.mapper

import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmDto
import com.example.markhetfarmerclient.core.data.local.entity.FarmEntity
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.core.presentation.utils.getCropType
import com.example.markhetfarmerclient.home.domain.modal.Coordinates
import com.example.markhetfarmerclient.home.domain.modal.Farm

fun Farmer.toFarmerEntity(): FarmerEntity{
	return FarmerEntity(
		farmerId = farmerId!!,
		district = district!!,
		isVerified = isVerified!!,
		language = language!!,
		mobileNumber = mobileNumber!!,
		name = name!!,
		pincode = pincode!!,
		taluk = taluk!!,
		village = village!!,
		selectedCrops = crops.map { getCropName(it) },
		extraCrops = extraCrops,
	)
}

fun FarmerEntity.toFarmer(): Farmer{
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
		village = village
	)
}

fun FarmDto.toFarmEntity(): FarmEntity {
	return FarmEntity(
		farmId = id,
		latitude = coordinates.coordinates[1],
		longitude = coordinates.coordinates[0],
		district = district ?: "",
		isVerified = isVerified == true,
		taluk = taluk ?: "",
		village = village ?: ""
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