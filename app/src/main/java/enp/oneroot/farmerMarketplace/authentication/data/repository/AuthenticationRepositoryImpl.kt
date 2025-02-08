package enp.oneroot.farmerMarketplace.authentication.data.repository

import enp.oneroot.farmerMarketplace.authentication.data.remote.networking.AuthDataSource
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.ExtraCropsRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.LoginRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SendOtpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateDeviceIdRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateFcmRequest
import enp.oneroot.farmerMarketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.data.local.mapper.toFarmerEntity
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.crops.data.remote.networking.CropsDataSource
import java.net.URLEncoder

class AuthenticationRepositoryImpl(
	private val authDataSource: AuthDataSource,
	private val cropsDataSource: CropsDataSource,
	private val farmerDao: FarmerDao,
) : AuthenticationRepository {
	
	private val TAG = "AuthenticationRepository"
	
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
		district: String,
		fcmToken: String,
		identity: String,
		language: String,
		mobileNumber: String,
		name: String,
		taluk: String,
		village: String,
		pincode: String,
		crops: List<String>,
	) : Result<Auth, NetworkError> {
		val response = authDataSource.signUpUser(
			SignUpRequest(
				deviceId = deviceId,
				district = district,
				fcmToken = fcmToken,
				identity = identity,
				language = language,
				mobileNumber = mobileNumber,
				name = name,
				taluk = taluk,
				village = village,
				pincode = pincode,
				cropNames = crops
			)
		)
		return response
	}
	
	override suspend fun getPincodeInfo(pincode: String): Result<PincodeInfoList, NetworkError> {
		val response = authDataSource.getPincodeInfo(pincode)
		return  response
	}
	
	override suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError> {
		val response = authDataSource.getCoordinates(address = address)
		return  response
	}
	
	override suspend fun updateTokens(
		farmerId: String,
		fcmToken: String,
		deviceId: String
	): Result<Unit, NetworkError> {
		val response = authDataSource
			.updateFcmToken(
				id = farmerId,
				request = UpdateFcmRequest(
					fcmToken = fcmToken
				)
			)
		authDataSource
			.updateDeviceId(
				id = farmerId,
				request = UpdateDeviceIdRequest(
					deviceId = deviceId
				)
			)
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
}