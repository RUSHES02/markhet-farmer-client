package com.example.markhetfarmerclient.profile.data.repository

import com.example.markhetfarmerclient.core.data.local.dao.FarmerDao
import com.example.markhetfarmerclient.core.data.local.entity.FarmerEntity
import com.example.markhetfarmerclient.core.data.local.mapper.toFarmer
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.profile.data.remote.networking.ProfileDataSource
import com.example.markhetfarmerclient.profile.data.remote.request.LogoutUserRequest
import com.example.markhetfarmerclient.profile.domain.ProfileRepository
import com.example.markhetfarmerclient.profile.domain.modal.UpdateUser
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