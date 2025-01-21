package enp.oneroot.farmerMarketplace.core.domain

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.FarmerDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result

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