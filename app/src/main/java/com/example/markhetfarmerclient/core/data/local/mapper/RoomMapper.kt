package com.example.markhetfarmerclient.core.data.local.mapper

import com.example.markhetfarmerclient.core.domain.modal.Buyer
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.core.presentation.utils.getCropType

fun Buyer.toBuyerEntity(): FarmerEntity{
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

fun FarmerEntity.toBuyer(): Buyer{
	return Buyer(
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