package com.example.markhetfarmerclient.authentication.data.remote.mapper

import com.example.markhetfarmerclient.authentication.data.remote.dto.AuthenticateDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmerDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.GetCoordinatesDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.PinCodeResponseDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.PincodeDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.SendOtpDto
import com.example.markhetfarmerclient.authentication.domain.modal.Auth
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfo
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfoList
import com.example.markhetfarmerclient.authentication.domain.modal.RefreshToken
import com.example.markhetfarmerclient.authentication.domain.modal.SendOtp
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.presentation.utils.getCropType
import com.example.markhetfarmerclient.home.domain.modal.Coordinates
import com.example.markhetfarmerclient.home.domain.modal.Farm

fun SendOtpDto.toSendOtp(): SendOtp {
	return SendOtp(
		message = message,
		details = data.details
	)
}

fun PinCodeResponseDto.toPinCodeResponse(): PincodeInfoList {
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

fun AuthenticateDto.toAuth(): Auth {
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

fun GetCoordinatesDto.toCoordinates(): Coordinates {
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
		isVerified = isVerified ?: false,
		taluk = taluk ?: "",
		village = village ?: ""
	)
}