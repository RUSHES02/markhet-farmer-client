package com.example.markhetfarmerclient.home.domain

import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.home.domain.modal.Crop
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
	suspend fun getTenderCoconuts(page: Int, limit: Int): Result<List<Crop>, NetworkError>
	suspend fun getBuyerDetails(): Flow<Farmer>
	suspend fun getCropById(id: String): Result<Crop, NetworkError>
}