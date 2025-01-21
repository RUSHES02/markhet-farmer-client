package enp.oneroot.farmerMarketplace.profile.data.repository

import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.data.local.entity.FarmerEntity
import enp.oneroot.farmerMarketplace.core.data.local.mapper.toFarmer
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.profile.data.remote.networking.ProfileDataSource
import enp.oneroot.farmerMarketplace.profile.data.remote.request.LogoutUserRequest
import enp.oneroot.farmerMarketplace.profile.domain.ProfileRepository
import enp.oneroot.farmerMarketplace.profile.domain.modal.UpdateUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class ProfileRepositoryImpl(
	private val profileDataSource: ProfileDataSource,
	private val farmerDao: FarmerDao
): ProfileRepository  {
	override suspend fun updateMobileNumber(mobileNumber: String): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
		buyerEntity = buyerEntity.copy(mobileNumber = mobileNumber)
		farmerDao.updateFarmer(buyerEntity)
		val response = profileDataSource.updatePhoneNumber(mobileNumber, buyerEntity.farmerId)
		return response
	}
	
	override suspend fun updatePrice(price: Double): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
//		buyerEntity = buyerEntity.copy(price = mobileNumber)
		farmerDao.updateFarmer(buyerEntity)
		val response = profileDataSource.updatePrice(price, buyerEntity.farmerId)
		return response
	}
	
	override suspend fun updateLanguage(language: String): Result<UpdateUser, NetworkError> {
		var buyerEntity = getBuyerEntity().first()
		buyerEntity = buyerEntity.copy(language = language)
		farmerDao.updateFarmer(buyerEntity)
		val response = profileDataSource.updateLanguage(language, buyerEntity.farmerId)
		return response
	}
	
	override suspend fun getFarmerDetails(): Flow<Farmer> {
		return farmerDao.getFarmerDetails().map { it.toFarmer() }
	}
	
	override suspend fun logoutUser(deviceId: String, userId: String): Result<Unit, NetworkError> {
		return profileDataSource.logoutUser(
			LogoutUserRequest(
				deviceId = deviceId,
				userId = userId
			)
		)
	}
	
	fun getBuyerEntity(): Flow<FarmerEntity>{
		return farmerDao.getFarmerDetails()
	}
}