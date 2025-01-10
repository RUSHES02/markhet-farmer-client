package com.example.markhetfarmerclient.crops.domain

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import kotlinx.coroutines.flow.Flow

interface CropsRepository {
	suspend fun createCrops(farmId: String, cropTypes: CropTypes): Result<Unit, NetworkError>
	suspend fun addCrop(superCrop: SuperCrop, farmId: String)
	suspend fun getCropList(): List<Crop>
	suspend fun getCropDetails(cropType: CropTypes, id: String): SuperCrop
	suspend fun deleteCrop(cropType: CropTypes, id: String): Result<Unit, NetworkError>
}