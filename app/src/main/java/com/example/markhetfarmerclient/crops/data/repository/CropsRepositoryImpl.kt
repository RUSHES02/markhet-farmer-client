package com.example.markhetfarmerclient.crops.data.repository

import android.util.Log
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.presentation.utils.CropHelper.Companion.getCropName
import com.example.markhetfarmerclient.crops.data.local.dao.BananaDao
import com.example.markhetfarmerclient.crops.data.local.dao.CropsDao
import com.example.markhetfarmerclient.crops.data.local.dao.DryCoconutDao
import com.example.markhetfarmerclient.crops.data.local.dao.TenderCoconutDao
import com.example.markhetfarmerclient.crops.data.local.dao.TurmericDao
import com.example.markhetfarmerclient.crops.data.local.entity.CropEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toBanana
import com.example.markhetfarmerclient.crops.data.local.mapper.toBananaEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toCrops
import com.example.markhetfarmerclient.crops.data.local.mapper.toDryCoconut
import com.example.markhetfarmerclient.crops.data.local.mapper.toDryCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toTenderCoconut
import com.example.markhetfarmerclient.crops.data.local.mapper.toTenderCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toTurmeric
import com.example.markhetfarmerclient.crops.data.local.mapper.toTurmericEntity
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.data.remote.networking.CropsDataSource
import com.example.markhetfarmerclient.crops.data.remote.request.BananaRequest
import com.example.markhetfarmerclient.crops.data.remote.request.DryCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TenderCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TurmericRequest
import com.example.markhetfarmerclient.crops.data.remote.request.toBananaRequest
import com.example.markhetfarmerclient.crops.data.remote.request.toDryCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.toJsonObject
import com.example.markhetfarmerclient.crops.data.remote.request.toTenderCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.toTurmericRequest
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric
import kotlinx.coroutines.flow.first

class CropsRepositoryImpl(
	private val cropsDataSource: CropsDataSource,
	private val cropsDao: CropsDao,
	private val tenderCoconutDao: TenderCoconutDao,
	private val dryCoconutDao: DryCoconutDao,
	private val turmericDao: TurmericDao,
	private val bananaDao: BananaDao
): CropsRepository{
	private val TAG = "CropRepo"
	
	override suspend fun createCrops(
		farmId: String,
		cropTypes: CropTypes
	): Result<Unit, NetworkError> {
		
		val response = when (cropTypes){
			CropTypes.TENDER_COCONUT -> {
				cropsDataSource
					.createTenderCoconut(
						request = TenderCoconutRequest(),
						farmId = farmId
					)
			}
			CropTypes.DRY_COCONUT -> {
				cropsDataSource
					.createDryCoconut(
						request = DryCoconutRequest(),
						farmId = farmId
					)
			}
			CropTypes.TURMERIC -> {
				cropsDataSource
					.createTurmeric(
						request = TurmericRequest(),
						farmId = farmId
					)
			}
			CropTypes.BANANA -> {
				cropsDataSource
					.createBanana(
						request = BananaRequest(),
						farmId = farmId
					)
			}
		}
		
		return when (response){
			is Result.Error -> {
				response
			}
			is Result.Success -> {
				when (response.data.data){
					is BananaDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id!!,
								name = "Banana",
								farmId = farmId,
								isReadyToHarvest = response.data.data.isReadyToHarvest == true
							)
						)
						
						bananaDao.upsertBanana(
							banana = response.data.data.toBananaEntity().copy(farmId = farmId)
						)
					}
					is DryCoconutDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id!!,
								name = "Dry Coconut",
								farmId = farmId,
								isReadyToHarvest = response.data.data.isReadyToHarvest == true
							)
						)
						
						dryCoconutDao.upsertDryCoconut(
							dryCoconut = response.data.data.toDryCoconutEntity().copy(farmId = farmId)
						)
					}
					is TenderCoconutDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id!!,
								name = "Tender Coconut",
								farmId = farmId,
								isReadyToHarvest = response.data.data.isReadyToHarvest == true
							)
						)
						
						tenderCoconutDao.upsertTenderCoconut(
							tenderCoconut = response.data.data.toTenderCoconutEntity().copy(farmId = farmId)
						)
					}
					is TurmericDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id!!,
								name = "Turmeric",
								farmId = farmId,
								isReadyToHarvest = response.data.data.isReadyToHarvest == true
							)
						)
						
						turmericDao.upsertTurmeric(
							turmeric = response.data.data.toTurmericEntity().copy(farmId = farmId)
						)
					}
					
					null -> {
					}
				}
				Result.Success(Unit)
			}
		}
	}
	
	override suspend fun updateCrop(
		superCrop: SuperCrop,
	): Result<Unit, NetworkError> {
		val response = when (superCrop){
			is Banana -> {
				Log.d("CropRepo", "UpdateRequest: ${superCrop.toBananaRequest().toJsonObject()}")
				cropsDataSource.updateBanana(
					request = superCrop.toBananaRequest(),
					cropId = superCrop.cropId
				)
			}
			
			is DryCoconut -> {
				Log.d("CropRepo", "UpdateRequest: ${superCrop.toDryCoconutRequest().toJsonObject()}")
				
				cropsDataSource.updateDryCoconut(
					request = superCrop.toDryCoconutRequest(),
					cropId = superCrop.cropId
				)
			}
			
			is TenderCoconut -> {
				Log.d("CropRepo", "UpdateRequest: ${superCrop.toTenderCoconutRequest().toJsonObject()}")
				
				cropsDataSource.updateTenderCoconut(
					request = superCrop.toTenderCoconutRequest(),
					cropId = superCrop.cropId
				)
			}
			
			is Turmeric -> {
				Log.d("CropRepo", "UpdateRequest: ${superCrop.toTurmericRequest().toJsonObject()}")
				
				cropsDataSource.updateTurmeric(
					request = superCrop.toTurmericRequest(),
					cropId = superCrop.cropId
				)
			}
			
			else -> {
				Log.d("CropRepo", "UpdateRequest: ${superCrop}")
				
				cropsDataSource.updateTenderCoconut(
					request = TenderCoconutRequest(),
					cropId = superCrop.cropId
				)
			}
		}
		
		return when (response){
			is Result.Error -> {
				response
			}
			is Result.Success -> {
				when (response.data.data){
					is BananaDto -> {
						Log.d(TAG, "updated Crop: ${response.data.data.toBananaEntity()}")
						bananaDao.upsertBanana(
							banana = response.data.data.toBananaEntity()
						)
					}
					is DryCoconutDto -> {
						dryCoconutDao.upsertDryCoconut(
							dryCoconut = response.data.data.toDryCoconutEntity()
						)
					}
					is TenderCoconutDto -> {
						tenderCoconutDao.upsertTenderCoconut(
							tenderCoconut = response.data.data.toTenderCoconutEntity()
						)
					}
					is TurmericDto -> {
						turmericDao.upsertTurmeric(
							turmeric = response.data.data.toTurmericEntity()
						)
					}
					
					null -> {
					
					}
				}
				cropsDao.updateIsReadyToHarvest(
					cropId = superCrop.cropId,
					isReadyToHarvest = response.data.data.isReadyToHarvest == true
				)
				Result.Success(Unit)
			}
		}
	}
	
	override suspend fun addCrop(superCrop: SuperCrop, farmId: String) {
		when (superCrop){
			is Banana -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = superCrop.cropId,
						name = "Banana",
						farmId = farmId,
						isReadyToHarvest = superCrop.isReadyToHarvest == true
					)
				)
				bananaDao.upsertBanana(
					banana = superCrop.toBananaEntity()
				)
			}
			is DryCoconut -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = superCrop.cropId,
						name = "Dry Coconut",
						farmId = farmId,
						isReadyToHarvest = superCrop.isReadyToHarvest == true
					)
				)
				dryCoconutDao.upsertDryCoconut(
					dryCoconut = superCrop.toDryCoconutEntity()
				)
			}
			is TenderCoconut -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = superCrop.cropId,
						name = "Tender Coconut",
						farmId = farmId,
						isReadyToHarvest = superCrop.isReadyToHarvest == true
					)
				)
				tenderCoconutDao.upsertTenderCoconut(
					tenderCoconut = superCrop.toTenderCoconutEntity()
				)
			}
			is Turmeric -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = superCrop.cropId,
						name = "Turmeric",
						farmId = farmId,
						isReadyToHarvest = superCrop.isReadyToHarvest == true
					)
				)
				turmericDao.upsertTurmeric(
					turmeric = superCrop.toTurmericEntity()
				)
			}
		}
	}
	
	override suspend fun getCropList(): List<Crop> {
		return cropsDao.getAllCrops().first().map { it.toCrops() }
	}
	
	override suspend fun getCropDetails(
		cropType: CropTypes,
		id: String
	): SuperCrop {
		val crop: SuperCrop = when (cropType) {
			CropTypes.TENDER_COCONUT -> {
				tenderCoconutDao.getTenderCoconutById(cropId = id).toTenderCoconut()
			}
			CropTypes.DRY_COCONUT -> {
				dryCoconutDao.getDryCoconutById(cropId = id).toDryCoconut()
			}
			CropTypes.TURMERIC -> {
				turmericDao.getTurmericById(cropId = id).toTurmeric()
			}
			CropTypes.BANANA -> {
				Log.d(TAG, "getCropDetails: ${bananaDao.getBananaById(cropId = id).toBanana()}")
				bananaDao.getBananaById(cropId = id).toBanana()
			}
		}
		
		return crop
	}
	
	override suspend fun deleteCrop(
		cropType: CropTypes,
		cropId: String
	): Result<Unit, NetworkError> {
		val response = cropsDataSource.deleteCrop(cropName = getCropName(cropType), cropId = cropId)
		
		when (response){
			is Result.Error -> {}
			is Result.Success -> {
				cropsDao.deleteCropById(cropId)
				when (cropType){
					CropTypes.TENDER_COCONUT -> {
						tenderCoconutDao.deleteTenderCoconutById(cropId)
					}
					CropTypes.DRY_COCONUT -> {
						dryCoconutDao.deleteDryCoconutById(cropId)
					}
					CropTypes.TURMERIC -> {
						turmericDao.deleteTurmericById(cropId)
					}
					CropTypes.BANANA -> {
						bananaDao.deleteBananaById(cropId)
					}
				}
			}
		}
		
		return response
	}
}