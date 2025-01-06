package com.example.markhetfarmerclient.home.presentation.viewModel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetfarmerclient.core.data.local.CropTypeManager
import com.example.markhetfarmerclient.core.data.local.FarmerCoordinateManager
import com.example.markhetfarmerclient.core.data.local.LastSessionManager
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.ErrorEvent
import com.example.markhetfarmerclient.core.domain.util.onError
import com.example.markhetfarmerclient.core.domain.util.onSuccess
import com.example.markhetfarmerclient.home.domain.HomeRepository
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.home.presentation.state.GetCropListState
import com.example.markhetfarmerclient.home.presentation.state.GetCropState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeViewModel (
	private val homeRepository: HomeRepository,
	cropTypeManager: CropTypeManager,
	private val lastSessionManager: LastSessionManager,
	private val coordinateManager: FarmerCoordinateManager
): ViewModel() {
	
	private val TAG = "HOME VIEW MODEL"
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	val cropType = cropTypeManager.getCropType()
	var farmerFlow = mutableStateOf<Farmer?>(null)
		private set
	
	fun getFarmerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
			homeRepository.getFarmerDetails().collect { buyer ->
				farmerFlow.value = buyer
			}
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
	
	private val _cropsState = MutableStateFlow(GetCropListState<Crop>())
	val cropState = _cropsState
		.onStart {
			getFarmerDetails()
			isFirstSession()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000L),
			initialValue = GetCropListState()
		)
	
	private val _getCropState = MutableStateFlow(GetCropState<Crop>())
	val getCropState = _getCropState.asStateFlow()
	fun getCropById(id: String){
		viewModelScope.launch(Dispatchers.IO){
			_getCropState.update { it.copy( loading = true) }
			homeRepository
				.getCropById(id)
				.onSuccess { crop ->
					_getCropState.update {
						it.copy(
							loading = false,
							success = true,
							crop = crop
						)
					}
				}
				.onError {
					_getCropState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(it))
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