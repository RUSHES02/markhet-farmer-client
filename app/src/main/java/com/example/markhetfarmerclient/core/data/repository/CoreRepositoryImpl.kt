package com.example.markhetfarmerclient.core.data.repository

import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmerDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetfarmerclient.authentication.data.remote.request.RefreshTokenRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.UpdateFcmTokenRequest
import com.example.markhetfarmerclient.core.data.networking.CoreDataSource
import com.example.markhetfarmerclient.core.domain.CoreRepository
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result

class CoreRepositoryImpl(
	private val coreDataSource: CoreDataSource
): CoreRepository {
	override suspend fun refreshToken(
		refreshToken: String,
		accessToken: String,
	): Result<RefreshTokenDto, NetworkError> {
		val response = coreDataSource.refreshAccessToken(
			RefreshTokenRequest(
				refreshToken = refreshToken,
//				accessToken = accessToken
			)
		)
		
		return response
	}
	
	override suspend fun updateFcmToken(
		deviceId: String?,
		fcmToken: String,
		userId: String,
	): Result<FarmerDto, NetworkError> {
		val response = coreDataSource.updateFcmToken(
			request = UpdateFcmTokenRequest(
				fcmToken = fcmToken
			),
			userId = userId
		)
		
		return response
	}
}