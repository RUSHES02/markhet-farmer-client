package enp.oneroot.farmerMarketplace.authentication.data.remote.mapper

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.AuthResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmerDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.GetCoordinatesResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.PinCodeResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.PincodeDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.SendOtpResponse
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.PincodeInfo
import enp.oneroot.farmerMarketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.farmerMarketplace.authentication.domain.modal.RefreshToken
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toBanana
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toDryCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTenderCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTurmeric
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType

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
			crops = cropNames.map { getCropType(it) },
			identity = it.identity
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
		superCrops = crops.map { crop ->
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