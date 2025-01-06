package com.example.markhetfarmerclient.crops.domain

import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric

interface CropsRepository {
	suspend fun createTenderCoconut(farmId: String): Result<TenderCoconut, NetworkError>
	suspend fun createDryCoconut(farmId: String): Result<DryCoconut, NetworkError>
	suspend fun createTurmeric(farmId: String): Result<Turmeric, NetworkError>
	suspend fun createBanana(farmId: String): Result<Banana, NetworkError>
}