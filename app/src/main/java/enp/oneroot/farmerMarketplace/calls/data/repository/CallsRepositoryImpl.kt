package enp.oneroot.farmerMarketplace.calls.data.repository

import androidx.appcompat.app.AppCompatDelegate
import enp.oneroot.farmerMarketplace.calls.domain.CallsRepository
import enp.oneroot.farmerMarketplace.calls.data.remote.mapper.toCall
import enp.oneroot.farmerMarketplace.calls.data.remote.networking.CallDataSource
import enp.oneroot.farmerMarketplace.calls.data.remote.request.CreateCallRequest
import enp.oneroot.farmerMarketplace.calls.domain.modal.Call
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName

class CallsRepositoryImpl(
	private val callDataSource: CallDataSource
): CallsRepository {
	override suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String,
		serviceNumber: String
	): Result<Call, NetworkError> {
		val response = callDataSource.createCall(
			request = CreateCallRequest(
				fromId = fromId,
				toId = toId,
				cropName = getCropName(cropType),
				cropId = cropId,
				serviceNumber = serviceNumber
			)
		).map { it.data.toCall() }
		return response
	}
	
	override suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call>, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val response = callDataSource
			.getCallLogs(page, limit, language = language)
			.map { it.data
				.map { it.toCall() }}
		return response
	}
	
	override suspend fun getServiceNumber(): Result<String, NetworkError> {
		val response = callDataSource.getServiceNumber()
		return response
	}
}