package com.example.markhetfarmerclient.home.data.repository

import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.home.domain.Paginator
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop

class GetCropsPaginator<Key, Item>(
	private val initialKey: Key,
	private val onLoadUpdated: (Boolean) -> Unit,
	private val onRequest: suspend (nextKey: Key) -> Result<List<SuperCrop>, NetworkError>,
	private val getNextKey: suspend (List<SuperCrop>) -> Key,
	private val onResult: suspend (Result<List<SuperCrop>, NetworkError>) -> Unit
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