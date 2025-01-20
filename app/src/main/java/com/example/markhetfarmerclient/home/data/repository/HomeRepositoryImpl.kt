package com.example.markhetfarmerclient.home.data.repository

import android.util.Log
import com.example.markhetfarmerclient.core.data.local.dao.FarmerDao
import com.example.markhetfarmerclient.core.data.local.mapper.toFarmer
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.core.presentation.utils.CropHelper.Companion.getCropName
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.data.remote.mapper.toBanana
import com.example.markhetfarmerclient.crops.data.remote.mapper.toDryCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTenderCoconut
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTurmeric
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.home.data.remote.networking.HomeDataSource
import com.example.markhetfarmerclient.home.domain.HomeRepository
import com.example.markhetfarmerclient.home.domain.modal.Price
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