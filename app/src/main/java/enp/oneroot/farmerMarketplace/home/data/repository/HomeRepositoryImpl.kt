package enp.oneroot.farmerMarketplace.home.data.repository

import android.util.Log
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmerDao
import enp.oneroot.farmerMarketplace.core.data.local.mapper.toFarmer
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName
import enp.oneroot.farmerMarketplace.core.presentation.utils.NetworkMonitor
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.MaizeDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.SunflowerDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toBanana
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toDryCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toMaize
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toSunflower
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTenderCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTurmeric
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.data.remote.networking.HomeDataSource
import enp.oneroot.farmerMarketplace.home.domain.HomeRepository
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.home.domain.modal.Price
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class HomeRepositoryImpl(
	private val homeDataSource: HomeDataSource,
	private val buyerDao: FarmerDao,
	private val networkMonitor: NetworkMonitor
//	private val pager: Pager<Int, CropEntity>
): HomeRepository {
	
	private val TAG = "HOME REPO"
	
	override suspend fun getFarmerDetails(): Flow<Farmer> {
		val farmer = buyerDao.getFarmerDetails().map { it.toFarmer() }
		Log.d("getFarmerDetails", "FarmId: ${farmer.first()}")
		return farmer
	}
	
	override suspend fun getCropById(id: String, cropType: CropTypes): Result<SuperCrop, NetworkError> {
		val response = homeDataSource
			.getCropById(
				crop = getCropName(cropType),
				id = id
			)
			.map { crop ->
				when (crop.data) {
					is TenderCoconutDto -> crop.data.toTenderCoconut()
					is DryCoconutDto -> crop.data.toDryCoconut()
					is TurmericDto -> crop.data.toTurmeric()
					is BananaDto -> crop.data.toBanana()
                    is MaizeDto -> crop.data.toMaize()
                    is SunflowerDto -> crop.data.toSunflower()
                }
			}
		
		Log.d(TAG, "getTenderCoconuts: $response")
		return response
	}
	
	override suspend fun getBuyers(
		cropType: CropTypes,
		page: Int,
		limit: Int
	): Result<List<Buyer>, NetworkError> {
		val response = homeDataSource.getBuyers(
			crop = getCropName(cropType),
			page = page,
			limit = limit
		)
		return  response
	}
}