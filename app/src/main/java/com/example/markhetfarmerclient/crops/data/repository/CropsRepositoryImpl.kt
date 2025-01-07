package com.example.markhetfarmerclient.crops.data.repository

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.data.local.dao.BananaDao
import com.example.markhetfarmerclient.crops.data.local.dao.CropsDao
import com.example.markhetfarmerclient.crops.data.local.dao.DryCoconutDao
import com.example.markhetfarmerclient.crops.data.local.dao.TenderCoconutDao
import com.example.markhetfarmerclient.crops.data.local.dao.TurmericDao
import com.example.markhetfarmerclient.crops.data.local.entity.CropEntity
import com.example.markhetfarmerclient.crops.data.local.entity.TenderCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toBananaEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toDryCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toTenderCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.mapper.toTurmericEntity
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.data.remote.mapper.toTenderCoconut
import com.example.markhetfarmerclient.crops.data.remote.networking.CropsDataSource
import com.example.markhetfarmerclient.crops.data.remote.request.BananaRequest
import com.example.markhetfarmerclient.crops.data.remote.request.DryCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TenderCoconutRequest
import com.example.markhetfarmerclient.crops.data.remote.request.TurmericRequest
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.Crop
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
	override suspend fun createCrops(
		farmId: String,
		cropTypes: CropTypes
	) {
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
		
		when (response){
			is Result.Error -> {}
			is Result.Success -> {
				when (response.data.data){
					is BananaDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id,
								name = "Banana",
								farmId = farmId
							)
						)
						
						bananaDao.upsertBanana(
							banana = response.data.data.toBananaEntity().copy(farmId = farmId)
						)
					}
					is DryCoconutDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id,
								name = "Dry Coconut",
								farmId = farmId
							)
						)
						
						dryCoconutDao.upsertDryCoconut(
							dryCoconut = response.data.data.toDryCoconutEntity().copy(farmId = farmId)
						)
					}
					is TenderCoconutDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id,
								name = "Tender Coconut",
								farmId = farmId
							)
						)
						
						tenderCoconutDao.upsertTenderCoconut(
							tenderCoconut = response.data.data.toTenderCoconutEntity().copy(farmId = farmId)
						)
					}
					is TurmericDto -> {
						cropsDao.upsertCrop(
							crop = CropEntity(
								cropId = response.data.data.id,
								name = "Turmeric",
								farmId = farmId
							)
						)
						
						turmericDao.upsertTurmeric(
							turmeric = response.data.data.toTurmericEntity().copy(farmId = farmId)
						)
					}
				}
			}
		}
	}
	
	override suspend fun addCrop(crop: Crop, farmId: String) {
		when (crop){
			is Banana -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = crop.cropId,
						name = "Banana",
						farmId = farmId
					)
				)
				bananaDao.upsertBanana(
					banana = crop.toBananaEntity()
				)
			}
			is DryCoconut -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = crop.cropId,
						name = "Dry Coconut",
						farmId = farmId
					)
				)
				dryCoconutDao.upsertDryCoconut(
					dryCoconut = crop.toDryCoconutEntity()
				)
			}
			is TenderCoconut -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = crop.cropId,
						name = "Tender Coconut",
						farmId = farmId
					)
				)
				tenderCoconutDao.upsertTenderCoconut(
					tenderCoconut = crop.toTenderCoconutEntity()
				)
			}
			is Turmeric -> {
				cropsDao.upsertCrop(
					crop = CropEntity(
						cropId = crop.cropId,
						name = "Turmeric",
						farmId = farmId
					)
				)
				turmericDao.upsertTurmeric(
					turmeric = crop.toTurmericEntity()
				)
			}
		}
	}
}