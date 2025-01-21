package enp.oneroot.farmerMarketplace.profile.domain

import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.profile.domain.modal.UpdateUser
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
	suspend fun updateMobileNumber(mobileNumber: String): Result<UpdateUser, NetworkError>
	
	suspend fun updatePrice(price: Double): Result<UpdateUser, NetworkError>
	
	suspend fun updateLanguage(language: String): Result<UpdateUser, NetworkError>
	
	suspend fun getFarmerDetails(): Flow<Farmer>
	
	suspend fun logoutUser(deviceId: String, userId: String): Result<Unit, NetworkError>
}