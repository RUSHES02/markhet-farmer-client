package com.example.markhetfarmerclient.crops.data.repository

import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.data.remote.networking.CropsDataSource
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import com.example.markhetfarmerclient.home.domain.modal.Banana
import com.example.markhetfarmerclient.home.domain.modal.DryCoconut
import com.example.markhetfarmerclient.home.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.home.domain.modal.Turmeric

class CropsRepositoryImpl(
	private val cropsDataSource: CropsDataSource
): CropsRepository{
	override suspend fun createTenderCoconut(farmId: String): Result<TenderCoconut, NetworkError> {
		TODO("Not yet implemented")
	}
	
	override suspend fun createDryCoconut(farmId: String): Result<DryCoconut, NetworkError> {
		TODO("Not yet implemented")
	}
	
	override suspend fun createTurmeric(farmId: String): Result<Turmeric, NetworkError> {
		TODO("Not yet implemented")
	}
	
	override suspend fun createBanana(farmId: String): Result<Banana, NetworkError> {
		TODO("Not yet implemented")
	}
}