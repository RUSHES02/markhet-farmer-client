package enp.oneroot.farmerMarketplace.crops.data.repository

import android.util.Log
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.CoordinatesRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.CreateFarmRequest
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm
import enp.oneroot.farmerMarketplace.core.data.local.dao.FarmDao
import enp.oneroot.farmerMarketplace.core.data.local.mapper.toFarmEntity
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName
import enp.oneroot.farmerMarketplace.crops.data.local.dao.BananaDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.CropsDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.DryCoconutDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.MaizeDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.SunflowerDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.TenderCoconutDao
import enp.oneroot.farmerMarketplace.crops.data.local.dao.TurmericDao
import enp.oneroot.farmerMarketplace.crops.data.local.entity.CropEntity
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toBanana
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toBananaEntity
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toCrops
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toDryCoconut
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toDryCoconutEntity
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toMaze
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toMazeEntity
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toSunflower
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toSunflowerEntity
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toTenderCoconut
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toTenderCoconutEntity
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toTurmeric
import enp.oneroot.farmerMarketplace.crops.data.local.mapper.toTurmericEntity
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.MaizeDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.SunflowerDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.data.remote.networking.CropsDataSource
import enp.oneroot.farmerMarketplace.crops.data.remote.request.BananaRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.DryCoconutRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.HarvestHistoryRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.TenderCoconutRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.TurmericRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.toBananaRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.toDryCoconutRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.toTenderCoconutRequest
import enp.oneroot.farmerMarketplace.crops.data.remote.request.toTurmericRequest
import enp.oneroot.farmerMarketplace.crops.domain.CropsRepository
import enp.oneroot.farmerMarketplace.crops.domain.modal.Banana
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.crops.domain.modal.DryCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.crops.domain.modal.TenderCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Turmeric
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import kotlinx.coroutines.flow.first

class CropsRepositoryImpl(
	private val farmDao: FarmDao,
	private val cropsDataSource: CropsDataSource,
	private val cropsDao: CropsDao,
	private val tenderCoconutDao: TenderCoconutDao,
	private val dryCoconutDao: DryCoconutDao,
	private val turmericDao: TurmericDao,
	private val bananaDao: BananaDao,
	private val maizeDao: MaizeDao,
	private val sunflowerDao: SunflowerDao,
): CropsRepository{
	private val TAG = "CropRepo"
	
	override suspend fun createFarm(
		district: String,
		taluk: String,
		village: String,
		pincode: String,
		coordinates: Coordinates,
	): Result<Farm, NetworkError> {
		val response = cropsDataSource
			.createFarms(
				CreateFarmRequest(
					coordinates = CoordinatesRequest(
						coordinates = listOf(
							coordinates.longitude,
							coordinates.latitude
						),
						type = "Point"
					),
					district = district,
					pincode = pincode,
					taluk = taluk,
					village = village,
				)
			)
		when (response) {
			is Result.Error -> {
			}
			is Result.Success -> {
				farmDao.upsertFarm(response.data.toFarmEntity())
			}
		}
		
		return response
	}
	
	override suspend fun getFarm(): Result<Farm, NetworkError> {
//		cropsDao.clearAllCrops()
		val response = cropsDataSource
			.getFarms()
		when (response) {
			is Result.Error -> {
			}
			is Result.Success -> {
				Log.d("getFarm", "FarmId: ${response.data.toFarmEntity()}")
				farmDao.upsertFarm(response.data.toFarmEntity())
			}
		}
		return response
	}
	
	override suspend fun createCrops(
		farmId: String,
		cropTypes: CropTypes,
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

            CropTypes.MAIZE -> TODO()
            CropTypes.SUNFLOWER -> TODO()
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

                    is MaizeDto -> TODO()
                    is SunflowerDto -> TODO()
                }
				Result.Success(Unit)
			}
		}
	}
	
	override suspend fun deleteCrop(
		cropType: CropTypes,
		cropId: String,
	): Result<Unit, NetworkError> {
		val response = cropsDataSource.deleteCrop(cropName = getCropName(cropType), cropId = cropId)
		
		when (response){
			is Result.Error -> {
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

                    CropTypes.MAIZE -> {
						maizeDao.deleteMazeById(cropId)
					}
                    CropTypes.SUNFLOWER -> {
						sunflowerDao.deleteSunflowerById(cropId)
					}
                }
			}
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

                    CropTypes.MAIZE -> {
						maizeDao.deleteMazeById(cropId)
					}
                    CropTypes.SUNFLOWER -> {
						sunflowerDao.deleteSunflowerById(cropId)
					}
                }
			}
		}
		
		return response
	}
	
	override suspend fun updateCropLocal(
		superCrop: SuperCrop,
	){
		when (superCrop){
			is Banana -> {
				bananaDao.upsertBanana(
					banana = superCrop.toBananaEntity()
				)
			}
			is DryCoconut -> {
				dryCoconutDao.upsertDryCoconut(
					dryCoconut = superCrop.toDryCoconutEntity()
				)
			}
			is TenderCoconut -> {
				tenderCoconutDao.upsertTenderCoconut(
					tenderCoconut = superCrop.toTenderCoconutEntity()
				)
			}
			is Turmeric -> {
				turmericDao.upsertTurmeric(
					turmeric = superCrop.toTurmericEntity()
				)
			}
		}
		cropsDao.updateIsReadyToHarvest(
			cropId = superCrop.cropId,
			isReadyToHarvest = superCrop.isReadyToHarvest == true
		)
		Log.d(TAG, "updateCropLocal: ${superCrop} || ${superCrop.isReadyToHarvest == true}")
	}
	
	override suspend fun updateCrop(
		superCrop: SuperCrop
	): Result<Unit, NetworkError> {
		val response = when (superCrop){
			is Banana -> {
				cropsDataSource.updateBanana(
					request = superCrop.toBananaRequest(),
					cropId = superCrop.cropId
				)
			}
			
			is DryCoconut -> {
				cropsDataSource.updateDryCoconut(
					request = superCrop.toDryCoconutRequest(),
					cropId = superCrop.cropId
				)
			}
			
			is TenderCoconut -> {
				cropsDataSource.updateTenderCoconut(
					request = superCrop.toTenderCoconutRequest(),
					cropId = superCrop.cropId
				)
			}
			
			is Turmeric -> {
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

                    is MaizeDto -> {
						maizeDao.upsertMaze(
							maze = response.data.data.toMazeEntity()
						)
					}
                    is SunflowerDto -> {
						sunflowerDao.upsertSunflower(
							sunflower = response.data.data.toSunflowerEntity()
						)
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
	
	override suspend fun createHarvestHistory(
		crop: CropTypes,
		cropId: String,
		rth: Boolean
	): Result<Unit, NetworkError> {
		val response = cropsDataSource
			.createHarvestHistory(
				HarvestHistoryRequest(
					cropName = getCropName(crop),
					cropId = cropId,
					status = if (rth) "ON" else "OFF"
				)
			)
		
		return response
	}
	
	override suspend fun addCropLocal(
		superCrop: SuperCrop,
		farmId: String,
	) {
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
				Log.d(TAG, "addCrop: ${superCrop} || ${superCrop.isReadyToHarvest == true}")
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
				bananaDao.getBananaById(cropId = id).toBanana()
			}

            CropTypes.MAIZE -> {
				maizeDao.getMazeById(cropId = id).toMaze()
			}
            CropTypes.SUNFLOWER -> {
				sunflowerDao.getSunflowerById(cropId = id).toSunflower()
			}
        }
		
		return crop
	}
	
	override suspend fun updateCropsInUser(crops: List<String>, id: String) {
	
	}
}