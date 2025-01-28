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
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toBanana
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toDryCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTenderCoconut
import enp.oneroot.farmerMarketplace.crops.data.remote.mapper.toTurmeric
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.data.remote.networking.HomeDataSource
import enp.oneroot.farmerMarketplace.home.domain.HomeRepository
import enp.oneroot.farmerMarketplace.home.domain.modal.Price
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HomeRepositoryImpl(
	private val homeDataSource: HomeDataSource,
	private val buyerDao: FarmerDao,
//	private val pager: Pager<Int, CropEntity>
): HomeRepository {
	
	private val TAG = "HOME REPO"
	
	override suspend fun getFarmerDetails(): Flow<Farmer> {
		return buyerDao.getFarmerDetails().map {  it.toFarmer() }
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
				}
			}
		
		Log.d(TAG, "getTenderCoconuts: $response")
		return response
	}
	
	override suspend fun getPrices(
		cropType: CropTypes,
		page: Int,
		limit: Int
	): Result<List<Price>, NetworkError> {
		val response = homeDataSource.getBuyers(
			crop = getCropName(cropType),
			page = page,
			limit = limit
		)
		return  response
	}
}

//	override suspend fun getTenderCoconuts(
//		page: Int,
//		limit: Int
//	): Result<List<Crop>, NetworkError> {
//		val cropType = cropTypeManager.getCropType()
//		val response = homeDataSource
//			.getCropsList(
//				crop = getCropName(cropType),
//				page = page,
//				limit = limit
//			)
//			.map{ response ->
//				response.data.mapNotNull { cropDto ->
//					when (cropDto) {
//						is TenderCoconutDto -> cropDto.toTenderCoconut()
//						is DryCoconutDto -> cropDto.toDryCoconut()
//						is TurmericDto -> cropDto.toTurmeric()
//						is BananaDto -> cropDto.toBanana()
//						else -> null
//					}
//				}
//			}
//
//		Log.d(TAG, "getTenderCoconuts: $response")
//		return response
//	}