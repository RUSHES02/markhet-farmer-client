package enp.oneroot.farmerMarketplace.authentication.data.remote.mapper

import android.util.Log
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.AuthenticateDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmerDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.GetCoordinatesDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.SendOtpDto
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm
import enp.oneroot.farmerMarketplace.authentication.domain.modal.RefreshToken
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toBanana
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toDryCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTenderCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTurmeric
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.MaizeDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.SunflowerDto
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toMaize
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toSunflower
import io.ktor.client.request.forms.formData
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.content.PartData

fun SendOtpDto.toSendOtp(): SendOtp {
	return SendOtp(
		message = message,
		details = data.details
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
            state = it.state,
			pincode = it.pincode,
			crops = cropNames.map { getCropType(it) },
			identity = it.identity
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

                is MaizeDto -> {
					crop.toMaize()
				}
                is SunflowerDto -> {
					crop.toSunflower()
				}
            }
		}
	)
}

fun SignUpRequest.toMultipartFormData(): List<PartData> {
	Log.d("SignUpRequest", "toMultipartFormData: $this")
	return formData {
		append("name", name)
		append("state", state)
		append("district", district)
		append("taluk", taluk)
		append("village", village)
//		append("pincode", pincode)
		append("mobileNumber", "+91$mobileNumber")
		append("identity", identity)
		append("language", language)
//		append("cropNames", cropNames)
		cropNames.forEach { crop ->
			append("cropNames", crop)
		}
		append("deviceId", deviceId)
		append("fcmToken", fcmToken)

		profileImage?.let { file ->
			append(
				key = "profileImage",
				value = file.readBytes(),
				headers = Headers.build {
					append(HttpHeaders.ContentType, ContentType.Image.JPEG.toString())
					append(HttpHeaders.ContentDisposition, "filename=\"${file.name}\"")
				}
			)
		}
	}
}
