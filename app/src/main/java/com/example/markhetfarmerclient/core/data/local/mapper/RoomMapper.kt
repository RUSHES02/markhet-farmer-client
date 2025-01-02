package com.example.markhetfarmerclient.core.data.local.mapper

import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.core.presentation.utils.getCropType

fun Farmer.toBuyerEntity(): FarmerEntity{
	return FarmerEntity(
		id = id!!,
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

fun FarmerEntity.toBuyer(): Farmer{
	return Farmer(
		id = id,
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