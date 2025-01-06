package com.example.markhetfarmerclient.crops.data.repository

import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.data.local.dao.BananaDao
import com.example.markhetfarmerclient.crops.data.local.dao.CropsDao
import com.example.markhetfarmerclient.crops.data.local.dao.DryCoconutDao
import com.example.markhetfarmerclient.crops.data.local.dao.TenderCoconutDao
import com.example.markhetfarmerclient.crops.data.local.dao.TurmericDao
import com.example.markhetfarmerclient.crops.data.local.entity.CropEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toBananaEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toDryCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toTenderCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toTurmericEntity
import com.example.markhetfarmerclient.crops.data.remote.networking.CropsDataSource
import com.example.markhetfarmerclient.crops.data.remote.request.BananaRequest
import com.example.markhetfarmerclient.crops.data.remote.request.DryCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TenderCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TurmericRequest
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric

class CropsRepositoryImpl(
	private val cropsDataSource: CropsDataSource,
	private val cropsDao: CropsDao,
	private val tenderCoconutDao: TenderCoconutDao,
	private val dryCoconutDao: DryCoconutDao,
	private val turmericDao: TurmericDao,
	private val bananaDao: BananaDao
): CropsRepository{
	override suspend fun createTenderCoconut(farmId: String): Result<TenderCoconut, NetworkError> {
		val response = cropsDataSource
			.createTenderCoconut(
				request = TenderCoconutRequest(),
				farmId = farmId
			)
		
		when (response){
			is Result.Error -> {
			}
			is Result.Success -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = response.data.cropId,
						name = "Tender Coconut",
						farmId = farmId
					)
				)
				
				tenderCoconutDao.upsertTenderCoconut(
					tenderCoconut = response.data.toTenderCoconutEntity().copy(farmId = farmId)
				)
			}
		}
		
		return response
	}
	
	override suspend fun createDryCoconut(farmId: String): Result<DryCoconut, NetworkError> {
		val response = cropsDataSource
			.createDryCoconut(
				request = DryCoconutRequest(),
				farmId = farmId
			)
		
		when (response){
			is Result.Error -> {
			}
			is Result.Success -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = response.data.cropId,
						name = "Dry Coconut",
						farmId = farmId
					)
				)
				
				dryCoconutDao.upsertDryCoconut(
					dryCoconut = response.data.toDryCoconutEntity().copy(farmId = farmId)
				)
			}
		}
		
		return response
	}
	
	override suspend fun createTurmeric(farmId: String): Result<Turmeric, NetworkError> {
		val response = cropsDataSource
			.createTurmeric(
				request = TurmericRequest(),
				farmId = farmId
			)
		
		when (response){
			is Result.Error -> {
			}
			is Result.Success -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = response.data.cropId,
						name = "Turmeric",
						farmId = farmId
					)
				)
				
				turmericDao.upsertTurmeric(
					turmeric = response.data.toTurmericEntity().copy(farmId = farmId)
				)
			}
		}
		
		return response
	}
	
	override suspend fun createBanana(farmId: String): Result<Banana, NetworkError> {
		val response = cropsDataSource
			.createBanana(
				request = BananaRequest(),
				farmId = farmId
			)
		
		when (response){
			is Result.Error -> {
			}
			is Result.Success -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = response.data.cropId,
						name = "Banana",
						farmId = farmId
					)
				)
				
				bananaDao.upsertBanana(
					banana = response.data.toBananaEntity().copy(farmId = farmId)
				)
			}
		}
		
		return response
	}
}