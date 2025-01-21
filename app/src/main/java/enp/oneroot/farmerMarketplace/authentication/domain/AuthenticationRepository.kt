package enp.oneroot.farmerMarketplace.authentication.domain

import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm

interface AuthenticationRepository {
	
	suspend fun sendOtp(
		mobileNumber: String
	): Result<SendOtp, NetworkError>
	
	suspend fun loginUser(
		mobileNumber: String, 
		otp: String,
		deviceId: String
	): Result<Auth, NetworkError>
	
	suspend fun signUpUser(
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
	): Result<Auth, NetworkError>
	
	suspend fun getPincodeInfo(
		pincode: String
	): Result<PincodeInfoList, NetworkError>
	
	suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError>
	
	suspend fun updateFcmToken(farmerId: String, fcmToken: String): Result<Unit, NetworkError>
	
	suspend fun createFarm(
		district: String,
		taluk: String,
		village: String,
		pincode: String,
		coordinates: Coordinates,
	): Result<Farm, NetworkError>
	
	suspend fun getFarm(): Result<Farm, NetworkError>
	
	suspend fun addExtraCrops(extraCrops: List<String>, id: String): Result<Unit, NetworkError>
	
	suspend fun saveUser(farmer: Farmer)
}