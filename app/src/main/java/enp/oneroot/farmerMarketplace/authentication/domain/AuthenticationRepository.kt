package enp.oneroot.farmerMarketplace.authentication.domain

import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import java.io.File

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
		profileImage: File? = null
	): Result<Auth, NetworkError>

	suspend fun updateTokens(farmerId: String, fcmToken: String): Result<Unit, NetworkError>
	
	suspend fun addExtraCrops(extraCrops: List<String>, id: String): Result<Unit, NetworkError>
	
	suspend fun saveUser(farmer: Farmer)

	suspend fun updateFcmToken(buyerId: String, fcmToken: String): Result<Unit, NetworkError>

	suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError>

	suspend fun getStates(): Result<List<String>, NetworkError>

	suspend fun getDistricts(state: String): Result<List<String>, NetworkError>

	suspend fun getTaluks(state: String, district: String): Result<List<String>, NetworkError>

	suspend fun getVillages(state: String, district: String, taluk: String): Result<List<String>, NetworkError>

	suspend fun getPincode(state: String, district: String, taluk: String, village: String): Result<String, NetworkError>

}