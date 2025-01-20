package com.example.markhetfarmerclient.home.domain

import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.home.domain.modal.Price
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
	suspend fun getFarmerDetails(): Flow<Farmer>
	suspend fun getCropById(id: String, cropType: CropTypes): Result<SuperCrop, NetworkError>
	suspend fun getPrices(cropType: CropTypes, page: Int, limit: Int): Result<List<Price>, NetworkError>
}