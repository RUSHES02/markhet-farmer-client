package com.example.markhetfarmerclient.calls.domain

import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

interface CallsRepository {
	suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String
	): Result<Call<out SuperCrop>, NetworkError>
	
	suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call<out SuperCrop>>, NetworkError>
	
	suspend fun getServiceNumber(): Result<String, NetworkError>
}