package com.example.markhetfarmerclient.calls.data.repository

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import com.example.markhetfarmerclient.calls.domain.CallsRepository
import com.example.markhetfarmerclient.calls.data.remote.mapper.toCall
import com.example.markhetfarmerclient.calls.data.remote.networking.CallDataSource
import com.example.markhetfarmerclient.calls.data.remote.request.CreateCallRequest
import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

class CallsRepositoryImpl(
	private val callDataSource: CallDataSource
): CallsRepository {
	private val TAG = "CallsRepository"
	override suspend fun createCall(
		fromId: String,
		toId: String,
		cropType: CropTypes,
		cropId: String
	): Result<Call<out SuperCrop>, NetworkError> {
		val response = callDataSource.createCall(
			request = CreateCallRequest(
				fromId = fromId,
				toId = toId,
				cropName = getCropName(cropType),
				cropId = cropId
			)
		).map { it.data.toCall() }
		Log.d(TAG, "createCall: $response")
		return response
	}
	
	override suspend fun getCallRecords(page: Int, limit: Int): Result<List<Call<out SuperCrop>>, NetworkError> {
		val language = AppCompatDelegate.getApplicationLocales().toLanguageTags()
		val response = callDataSource
			.getCallLogs(page, limit, language = language)
			.map { it.data
				.map { it.toCall() }}
		return response
	}
	
	override suspend fun getServiceNumber(): Result<String, NetworkError> {
		val response = callDataSource.getServiceNumber()
		Log.d(TAG, "getServiceNumber: $response")
		return response
	}
}