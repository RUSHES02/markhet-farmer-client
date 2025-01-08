package com.example.markhetfarmerclient.home.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetfarmerclient.core.data.local.LastSessionManager
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.ErrorEvent
import com.example.markhetfarmerclient.core.domain.util.onError
import com.example.markhetfarmerclient.core.domain.util.onSuccess
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.home.domain.HomeRepository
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
	
	private val _cropListFlow = MutableStateFlow(GetCropListState())
	val cropList = _cropListFlow.asStateFlow()
	fun getCropsList(){
		viewModelScope.launch(Dispatchers.IO){
			_cropListFlow.update { it.copy(loading = true) }
			val cropList = cropsRepository.getCropList()
			_cropListFlow.update {
				it.copy(
					loading = false,
					success = true,
					cropList = cropList
				)
			}
		}
	}
	
	private val _cropDetailsStates: MutableMap<CropTypes, MutableStateFlow<GetCropState>> = mutableMapOf()
	fun getCropState(cropType: CropTypes, id: String): StateFlow<GetCropState> {
		if (!_cropDetailsStates.containsKey(cropType)) {
			_cropDetailsStates[cropType] = MutableStateFlow(GetCropState())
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
	
	private val _priceState = mutableMapOf<CropTypes, MutableStateFlow<PriceState>>()
	fun getPricesByCrop(cropName: CropTypes): StateFlow<PriceState> {
		if (!_priceState.containsKey(cropName)) {
			_priceState[cropName] = MutableStateFlow(PriceState())
			fetchPricesByCrop(cropName)
		}
		return _priceState[cropName]!!
	}
	
	private fun fetchPricesByCrop(cropName: CropTypes) {
		viewModelScope.launch(Dispatchers.IO) {
			val cropState = _priceState[cropName] ?: return@launch
			cropState.value = PriceState(loading = true)
			
			homeRepository.getPrices(cropName)
				.onSuccess { priceList ->
					cropState.value = PriceState(
						loading = false,
						success = true,
						priceList = priceList
					)
				}
				.onError { error ->
					cropState.value = PriceState(
						loading = false,
						success = false,
						priceList = emptyList()
					)
					_events.send(ErrorEvent.Error(error))
				}
		}
	}
}


//	private val paginator: GetCropsPaginator<Int, Crop> = GetCropsPaginator(
//		initialKey = _cropsState.value.page,
//		onLoadUpdated = { loading ->
//			_cropsState.update { it.copy(isLoading = loading)}
//			_filterCrops.update { it.copy(isLoading = loading)}
//		},
//		onRequest = { nextPage ->
//			homeRepository.getTenderCoconuts(nextPage, 10)
//		},
//		getNextKey = {
//			_cropsState.value.page + 1
//		},
//		onResult = { result ->
//			val buyerCoordinates = coordinateManager.getCoordinates()
//			result
//				.onSuccess { items ->
//					_cropsState.update {
//						it.copy(
//							crops = (_cropsState.value.crops + items)
//								.distinctBy { it.cropId }
//								.map { crop ->
//									crop
//										.setDistance(
//											DistanceCalculator.haversine(
//												buyerCoordinates,
//												crop.farmer.coordinates
//											).roundToTwoDecimalPlaces()
//										)
//										.setScore()
//								},
//							page = _cropsState.value.page + 1,
//							endReached = items.isEmpty(),
//							isLoading = false,
//							success = true
//						)
//					}
//					_filterCrops.update {
//						it.copy(
//							crops = (_cropsState.value.crops + items)
//								.distinctBy { it.cropId }
//								.map { crop ->
//									crop
//										.setDistance(
//											DistanceCalculator.haversine(
//												buyerCoordinates,
//												crop.farmer.coordinates
//											).roundToTwoDecimalPlaces()
//										)
//										.setScore()
//								},
//							page = _cropsState.value.page + 1,
//							endReached = items.isEmpty(),
//							isLoading = false,
//							success = true
//						)
//					}
//				}
//				.onError { error ->
//					_cropsState.update {
//						it.copy(
//							error = error.message,
//							isLoading = false,
//							success = false
//						)
//					}
//					_events.send(ErrorEvent.Error(error))
//				}
//		}
//	)
//
//	fun getCrops(){
//		viewModelScope.launch{
//			paginator.loadNextItems()
//			Log.d(TAG,"Buyer Details: ${farmerFlow.value}")
//		}
//	}