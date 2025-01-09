package com.example.markhetfarmerclient.home.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetfarmerclient.core.data.local.LastSessionManager
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.ErrorEvent
import com.example.markhetfarmerclient.core.domain.util.onError
import com.example.markhetfarmerclient.core.domain.util.onSuccess
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import com.example.markhetfarmerclient.home.data.repository.GetBuyersPaginator
import com.example.markhetfarmerclient.home.domain.HomeRepository
import com.example.markhetfarmerclient.home.domain.modal.Price
import com.example.markhetfarmerclient.home.presentation.state.GetCropListState
import com.example.markhetfarmerclient.home.presentation.state.GetCropState
import com.example.markhetfarmerclient.home.presentation.state.PriceState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeViewModel (
	private val homeRepository: HomeRepository,
	private val cropsRepository: CropsRepository,
	private val lastSessionManager: LastSessionManager,
): ViewModel() {
	
	private val TAG = "HOME VIEW MODEL"
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	var farmerFlow = MutableStateFlow(Farmer())
		private set
	
	fun getFarmerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
			farmerFlow.value = homeRepository.getFarmerDetails()
			Log.d(TAG, "getBuyerDetails: ${farmerFlow.value}")
		}
	}
	
	private val _isFirstSession = MutableStateFlow(false)
	val isFirstSession: StateFlow<Boolean> = _isFirstSession
	fun isFirstSession(){
		viewModelScope.launch(Dispatchers.IO) {
			val lastDate = lastSessionManager.getLastSession()
			val formatedDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
			
			if (lastDate != formatedDate) {
				Log.d(TAG, "isFirstSessionIf: $lastDate || $formatedDate")
				lastSessionManager.saveLastSession(formatedDate)
				_isFirstSession.update { true }
			} else {
				Log.d(TAG, "isFirstSessionElse: $lastDate || $formatedDate")
				_isFirstSession.update { false }
			}
		}
	}
	
	private val _savedCropListState = MutableStateFlow(GetCropListState())
	val savedCropListState = _savedCropListState.asStateFlow()
	fun getSavedCrops(){
		viewModelScope.launch(Dispatchers.IO){
			_savedCropListState.update { it.copy(loading = true) }
			val cropList = cropsRepository.getCropList()
			_savedCropListState.update {
				it.copy(
					loading = false,
					success = true,
					cropList = cropList
				)
			}
			Log.d(TAG, "CropList: ${_savedCropListState.value}")
		}
	}
	
	private val _cropDetailsStates: MutableMap<CropTypes, MutableStateFlow<GetCropState>> = mutableMapOf()
	fun getCropState(cropType: CropTypes, id: String): StateFlow<GetCropState> {
		if (!_cropDetailsStates.containsKey(cropType)) {
			_cropDetailsStates[cropType] = MutableStateFlow(GetCropState(loading = true))
			getCropById(cropType = cropType, id = id)
		}
		return _cropDetailsStates[cropType]!!
	}
	fun getCropById(cropType: CropTypes, id: String){
		viewModelScope.launch(Dispatchers.IO){
			val cropState = _cropDetailsStates[cropType] ?: return@launch
			cropState.value = GetCropState(loading = true)
			val cropDetail = cropsRepository.getCropDetails(cropType, id)
			cropState.update {
				it.copy(
					loading = false,
					success = true,
					crop = cropDetail
				)
			}
		}
	}
	
//	private val _priceState = mutableMapOf<CropTypes, MutableStateFlow<PriceState>>()
//	fun getPricesByCrop(cropName: CropTypes): StateFlow<PriceState> {
//		if (!_priceState.containsKey(cropName)) {
//			_priceState[cropName] = MutableStateFlow(PriceState(loading = true))
//			fetchPricesByCrop(cropName)
//		}
//		return _priceState[cropName]!!
//	}
//
//	private fun fetchPricesByCrop(cropName: CropTypes) {
//		viewModelScope.launch(Dispatchers.IO) {
//			val cropState = _priceState[cropName] ?: return@launch
//			cropState.value = PriceState(loading = true)
//
//			homeRepository.getPrices(
//				cropType = cropName,
//				limit = 10,
//				page = 1
//			)
//				.onSuccess { priceList ->
//					cropState.value = PriceState(
//						loading = false,
//						success = true,
//						priceList = priceList
//					)
//				}
//				.onError { error ->
//					cropState.value = PriceState(
//						loading = false,
//						success = false,
//						priceList = emptyList()
//					)
//					_events.send(ErrorEvent.Error(error))
//				}
//		}
//	}
	
	private val _priceState = mutableMapOf<CropTypes, MutableStateFlow<PriceState>>()
	private val pricePaginators = mutableMapOf<CropTypes, GetBuyersPaginator<Int, Price>>()
	private val _currentPriceList = MutableStateFlow(PriceState())
	val currentPriceList = _currentPriceList.asStateFlow()
	fun getPricesByCrop(cropName: CropTypes): StateFlow<PriceState> {
		Log.d(TAG, "Get Prices2.1: ${_priceState[cropName]?.value?.priceList}")
		if (!_priceState.containsKey(cropName)) {
			Log.d(TAG, "Get Prices2.2: ${_priceState.containsKey(cropName)}")
			_priceState[cropName] = MutableStateFlow(PriceState())
			initializePricePaginator(cropName)
			loadNextPrices(cropName)
		}
		_currentPriceList.update {
			it.copy(
				priceList = _priceState[cropName]?.value?.priceList ?: emptyList()
		) }
		Log.d(TAG, "Get Prices2.3: ${_currentPriceList.value.priceList}")
		return _priceState[cropName]!!
	}
	
	private fun initializePricePaginator(cropName: CropTypes) {
		Log.d(TAG, "Get Prices3.1: $cropName")
		pricePaginators[cropName] = GetBuyersPaginator(
			initialKey = _priceState[cropName]?.value?.page ?: 1,
			onLoadUpdated = { loading ->
				Log.d(TAG, "Loading updated: $loading for $cropName")
				val priceState = _priceState[cropName] ?: return@GetBuyersPaginator
				priceState.update { it.copy(isLoading = loading) }
			},
			onRequest = { nextPage ->
				Log.d(TAG, "Get Prices3.2: $cropName")
				homeRepository.getPrices(
					cropType = cropName,
					page = nextPage,
					limit = 10
				)
			},
			getNextKey = {
				(_priceState[cropName]?.value?.page ?: 0) + 1
			},
			onResult = { result ->
				val priceState = _priceState[cropName] ?: return@GetBuyersPaginator
				result
					.onSuccess { items ->
						priceState.update { priceState ->
							priceState.copy(
								priceList = ( priceState.priceList + items).distinctBy { it.id },
								page = priceState.page + 1,
								endReached = items.isEmpty(),
								isLoading = false,
								success = true
							)
						}
						_currentPriceList.update {
							it.copy(
								priceList = priceState.value.priceList
							) }
					}
					.onError { error ->
						priceState.update {
							it.copy(
								error = error.message,
								isLoading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(error))
					}
			}
		)
	}
	
	fun loadNextPrices(cropName: CropTypes) {
		viewModelScope.launch {
			pricePaginators[cropName]?.loadNextItems()
		}
	}
	
}