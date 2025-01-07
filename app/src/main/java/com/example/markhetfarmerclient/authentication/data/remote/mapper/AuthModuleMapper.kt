package com.example.markhetfarmerclient.authentication.data.remote.mapper

import com.example.markhetfarmerclient.authentication.data.remote.dto.AuthResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmerDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.GetCoordinatesResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.PinCodeResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.PincodeDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.SendOtpResponse
import com.example.markhetfarmerclient.authentication.domain.modal.Auth
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfo
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfoList
import com.example.markhetfarmerclient.authentication.domain.modal.RefreshToken
import com.example.markhetfarmerclient.authentication.domain.modal.SendOtp
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.presentation.utils.getCropType
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.data.remote.mapper.toBanana
import com.example.markhetfarmerclient.crops.data.remote.mapper.toDryCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTenderCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTurmeric
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.home.domain.modal.Coordinates
import com.example.markhetfarmerclient.home.domain.modal.Farm

fun SendOtpResponse.toSendOtp(): SendOtp {
	return SendOtp(
		message = message,
		details = data.details
	)
}

fun PinCodeResponse.toPinCodeResponse(): PincodeInfoList {
	return PincodeInfoList(
		message = message,
		data = data.map { it.toPincodeInfo() },
		status = status
	)
}

fun PincodeDto.toPincodeInfo(): PincodeInfo {
	return PincodeInfo(
		district = district,
		taluk = taluk,
		state = state,
		pincode = pincode,
		village = village
	)
}

fun AuthResponse.toAuth(): Auth {
	return Auth(
		accessToken = data.accessToken,
		message = message,
		refreshToken = data.refreshToken,
		farmer = data.user?.toFarmer() ?: Farmer(),
		status = status
	)
}

fun FarmerDto?.toFarmer(): Farmer {
	this?.let {
		return Farmer(
			farmerId = it.id,
			name = it.name,
			mobileNumber = it.mobileNumber,
			district = it.district,
			taluk = it.taluk,
			village = it.village,
			isVerified = it.isVerified,
			language = it.language,
			pincode = it.pincode,
			crops = cropNames.map { getCropType(it) }
		)
	}
	return Farmer()
}

fun GetCoordinatesResponse.toCoordinates(): Coordinates {
	return Coordinates(
		latitude = data.latitude,
		longitude = data.longitude
	)
}

fun RefreshTokenDto.toRefreshToken(): RefreshToken {
	return RefreshToken(
		accessToken = accessToken,
		refreshToken = refreshToken
	)
}

fun FarmDto.toFarm(): Farm {
	return Farm(
		coordinates = Coordinates(
			latitude = coordinates.coordinates[1],
			longitude = coordinates.coordinates[0]
		),
		district = district ?: "",
		farmId = id,
		isVerified = isVerified == true,
		taluk = taluk ?: "",
		village = village ?: "",
		crops = crops.map { crop ->
			when(crop){
				is TenderCoconutDto -> {
					crop.toTenderCoconut()
				}
				is DryCoconutDto -> {
					crop.toDryCoconut()
				}
				
				is TurmericDto -> {
					crop.toTurmeric()
				}
				is BananaDto -> {
					crop.toBanana()
				}
			}
		}
	)
}