package com.example.markhetfarmerclient.core.domain

import com.example.markhetfarmerclient.authentication.data.remote.dto.FarmerDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result

interface CoreRepository{
	
	suspend fun refreshToken(
		refreshToken: String,
		accessToken: String
	): Result<RefreshTokenDto, NetworkError>
	
	suspend fun updateFcmToken(
		deviceId: String? = null,
		fcmToken: String,
		userId: String
	): Result<FarmerDto, NetworkError>
}