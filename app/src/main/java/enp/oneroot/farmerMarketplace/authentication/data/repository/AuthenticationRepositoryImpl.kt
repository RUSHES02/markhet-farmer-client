package enp.oneroot.farmerMarketplace.authentication.data.repository

import enp.oneroot.farmerMarketplace.authentication.data.remote.networking.AuthDataSource
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.ExtraCropsRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.LoginRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SendOtpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateFcmRequest
import enp.oneroot.farmerMarketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.data.local.mapper.toFarmerEntity
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.crops.data.remote.networking.CropsDataSource
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import java.io.File
import java.net.URLEncoder

class AuthenticationRepositoryImpl(
	private val authDataSource: AuthDataSource,
	private val cropsDataSource: CropsDataSource,
	private val farmerDao: FarmerDao,
) : AuthenticationRepository {

//	private val TAG = "AuthenticationRepository"

	override suspend fun sendOtp(mobileNumber: String): Result<SendOtp, NetworkError> {
		val encodedTemplate = URLEncoder.encode("MarkhetFarmer", "UTF-8")
		val response = authDataSource.sendOtp(
			SendOtpRequest(
				mobileNumber = mobileNumber,
				template = encodedTemplate
			)
		)
		return response
	}

	override suspend fun loginUser(
		mobileNumber: String,
		otp: String,
		deviceId: String
	) : Result<Auth, NetworkError> {
		val response = authDataSource.loginUser(
			LoginRequest(
				mobileNumber = mobileNumber,
				otp = otp,
				deviceId = deviceId
			)
		)
		return response
	}

	override suspend fun signUpUser(
		deviceId: String,
		state: String,
		district: String,
		taluk: String,
		village: String,
		pincode: String,
		crops: List<String>,
		fcmToken: String,
		identity: String,
		language: String,
		mobileNumber: String,
		name: String,
		coordinates: Coordinates,
		profileImage: File?,
	) : Result<Auth, NetworkError> {
		val response = authDataSource.signUpUser(
			SignUpRequest(
				name = name,
				state = state,
				district = district,
				taluk = taluk,
				village = village,
				pincode = pincode,
				mobileNumber = mobileNumber,
				deviceId = deviceId,
				fcmToken = fcmToken,
				identity = identity,
				language = language,
				cropNames = crops,
				profileImage = profileImage,
			)
		)
		return response
	}

	/**
	 * Updates the FCM (Firebase Cloud Messaging) token associated with a buyer.
	 *
	 * This function sends a request to the server to update the FCM token for a specific buyer.
	 * The updated token can then be used to send push notifications to the buyer's device.
	 *
	 * @param buyerId The unique identifier of the buyer whose FCM token needs to be updated.
	 * @param fcmToken The new FCM token to be associated with the buyer.
	 * @return A [Result] object that indicates the success or failure of the operation.
	 *         - [Result.Success] with [Unit] if the token was updated successfully.
	 *         - [Result.Failure] with a [NetworkError] if the update failed due to a network or server error.
	 */
	override suspend fun updateFcmToken(
		buyerId: String,
		fcmToken: String
	): Result<Unit, NetworkError> {
		val response = authDataSource
			.updateFcmToken(
				id = buyerId,
				request = UpdateFcmRequest(
					fcmToken = fcmToken
				)
			)
		return response
	}

	override suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError> {
		val response = authDataSource.getCoordinates(address = address)
		return  response
	}

	override suspend fun updateTokens(
		farmerId: String,
		fcmToken: String,
	): Result<Unit, NetworkError> {
		val response = authDataSource
			.updateFcmToken(
				id = farmerId,
				request = UpdateFcmRequest(
					fcmToken = fcmToken
				)
			)
//		authDataSource
//			.updateDeviceId(
//				id = farmerId,
//				request = UpdateDeviceIdRequest(
//					deviceId = deviceId
//				)
//			)
		return response
	}

	override suspend fun addExtraCrops(extraCrops: List<String>, id: String): Result<Unit, NetworkError> {
		val requestBody = mapOf(
			"meta" to listOf(
				ExtraCropsRequest(
					value = extraCrops
				)
			)
		)
		val response = cropsDataSource.addExtraCrops(requestBody, id)
		farmerDao.updateExtraCrops(id, extraCrops)
		return response
	}

	override suspend fun saveUser(farmer: Farmer) {
		farmerDao.updateFarmer(farmer.toFarmerEntity())
	}

	override suspend fun getStates(): Result<List<String>, NetworkError> {
		val response = authDataSource.getStates()
		return response
	}

	override suspend fun getDistricts(state: String): Result<List<String>, NetworkError> {
		val response = authDataSource.getDistricts(state = state)
		return response
	}

	override suspend fun getTaluks(
		state: String,
		district: String
	): Result<List<String>, NetworkError> {
		val response = authDataSource.getTaluk(state = state, district = district)
		return response
	}

	override suspend fun getVillages(
		state: String,
		district: String,
		taluk: String
	): Result<List<String>, NetworkError> {
		val response = authDataSource.getVillages(state = state, district = district, taluk = taluk)
		return response
	}

	override suspend fun getPincode(
		state: String,
		district: String,
		taluk: String,
		village: String
	): Result<String, NetworkError> {
		val response = authDataSource.getPincode(state = state, district = district, taluk = taluk, village = village)
		return response
	}
}