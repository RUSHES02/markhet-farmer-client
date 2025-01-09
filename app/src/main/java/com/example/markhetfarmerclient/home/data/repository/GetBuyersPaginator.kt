package com.example.markhetfarmerclient.home.data.repository

import android.util.Log
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.home.domain.Paginator
import com.example.markhetfarmerclient.home.domain.modal.Price


class GetBuyersPaginator<Key, Item>(
	private val initialKey: Key,
	private val onLoadUpdated: (Boolean) -> Unit,
	private val onRequest: suspend (nextKey: Key) -> Result<List<Price>, NetworkError>,
	private val getNextKey: suspend (List<Price>) -> Key,
	private val onResult: suspend (Result<List<Price>, NetworkError>) -> Unit
): Paginator<Key, Item> {
	
	private var currentKey = initialKey
	private var isMakingRequest = false
	
	override suspend fun loadNextItems() {
		if (isMakingRequest) {
			Log.d("Paginator", "Request already in progress.")
			return
		}
		
		Log.d("Paginator", "Starting request with key: $currentKey")
		isMakingRequest = true
		onLoadUpdated(true)
		
		try {
			val result = onRequest(currentKey)
			Log.d("Paginator", "Request completed: $result")
			
			onResult(result)
			
			when (result) {
				is Result.Success -> {
					currentKey = getNextKey(result.data)
					Log.d("Paginator", "Next key set to: $currentKey")
				}
				is Result.Error -> {
					Log.e("Paginator", "Error: ${result.error}")
				}
			}
		} catch (e: Exception) {
			Log.e("Paginator", "Exception during request: ${e.message}")
		} finally {
			isMakingRequest = false
			onLoadUpdated(false)
			Log.d("Paginator", "Request state reset.")
		}
	}
	
	override fun reset() {
		currentKey = initialKey
	}
}