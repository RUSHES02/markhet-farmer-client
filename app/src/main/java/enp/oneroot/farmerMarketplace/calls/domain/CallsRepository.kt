package enp.oneroot.farmerMarketplace.calls.domain

import enp.oneroot.farmerMarketplace.calls.domain.modal.Call
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop

interface CallsRepository {
	suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String,
		serviceNumber: String
	): Result<Call, NetworkError>
	
	suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call>, NetworkError>
	
	suspend fun getServiceNumber(): Result<String, NetworkError>
}