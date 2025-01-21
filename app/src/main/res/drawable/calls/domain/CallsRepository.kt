package com.oneroot.markhetbuyerclient.calls.domain

import com.oneroot.markhetbuyerclient.calls.domain.modal.Call
import com.oneroot.markhetbuyerclient.core.domain.CropTypes
import com.oneroot.markhetbuyerclient.core.domain.util.NetworkError
import com.oneroot.markhetbuyerclient.home.domain.modal.Crop

interface CallsRepository {
	suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String
	): Result<Call<out Crop>, NetworkError>
	
	suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call<out Crop>>, NetworkError>
	
	suspend fun getServiceNumber(): Result<String, NetworkError>
}