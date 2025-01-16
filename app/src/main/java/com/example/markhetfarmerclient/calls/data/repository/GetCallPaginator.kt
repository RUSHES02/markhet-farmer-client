package com.example.markhetfarmerclient.calls.data.repository

import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.home.domain.Paginator

class GetCallPaginator<Key, Item>(
	private val initialKey: Key,
	private val onLoadUpdated: (Boolean) -> Unit,
	private val onRequest: suspend (nextKey: Key) -> Result<List<Call<SuperCrop>>, NetworkError>,
	private val getNextKey: suspend (List<Call<SuperCrop>>) -> Key,
	private val onResult: suspend (Result<List<Call<SuperCrop>>, NetworkError>) -> Unit
): Paginator<Key, Item> {
	
	private var currentKey = initialKey
	private var isMakingRequest = false
	
	override suspend fun loadNextItems() {
		if(isMakingRequest) {
			return
		}
		isMakingRequest = true
		onLoadUpdated(true)
		val result = onRequest(currentKey)
		isMakingRequest = false
		
		onResult(result)
		when (result) {
			is Result.Success -> {
				currentKey = getNextKey(result.data)
			}
			is Result.Error -> {
				// Handle the error case
			}
		}

		onLoadUpdated(false)
	}
	
	override fun reset() {
		currentKey = initialKey
	}
}