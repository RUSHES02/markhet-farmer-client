package com.example.markhetfarmerclient.home.data.remote.mapper

import com.example.markhetfarmerclient.authentication.data.remote.dto.CoordinatesDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmDto
import com.example.markhetfarmerclient.home.domain.modal.Coordinates
import com.example.markhetfarmerclient.home.domain.modal.Farmer

fun FarmDto.toFarmer(): Farmer{
	return Farmer(
		farmId = id,
		coordinates = coordinates.toCoordinates(),
		village = village ?: "",
		taluk = taluk ?: "",
		district = district ?: "",
		pincode = user?.pincode ?: "",
		isFarmVerified = isVerified == true,
		farmerId = user?.id ?: "",
		isFarmerVerified = user?.isVerified == true,
		language = user?.language,
		farmerName = user?.name ?: ""
	)
}

fun CoordinatesDto.toCoordinates(): Coordinates{
	return Coordinates(
		latitude = coordinates[1],
		longitude = coordinates[0]
	)
}