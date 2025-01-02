package com.example.markhetfarmerclient.core.data.local.mapper

import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.core.presentation.utils.getCropType

fun Farmer.toBuyerEntity(): FarmerEntity{
	return FarmerEntity(
		id = id!!,
		crops = getCropName(crops),
		district = district!!,
		isVerified = isVerified!!,
		language = language!!,
		mobileNumber = mobileNumber!!,
		name = name!!,
		pincode = pincode!!,
		taluk = taluk!!,
		village = village!!
	)
}

fun FarmerEntity.toBuyer(): Farmer{
	return Farmer(
		id = id,
		crops = getCropType(crops),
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