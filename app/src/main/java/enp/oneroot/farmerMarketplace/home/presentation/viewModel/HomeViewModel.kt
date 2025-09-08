package enp.oneroot.farmerMarketplace.home.presentation.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import enp.oneroot.farmerMarketplace.calls.domain.CallsRepository
import enp.oneroot.farmerMarketplace.calls.presentation.state.CreateCallState
import enp.oneroot.farmerMarketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.farmerMarketplace.core.data.local.FarmerCoordinateManager
import enp.oneroot.farmerMarketplace.core.data.local.LastSessionManager
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.ErrorEvent
import enp.oneroot.farmerMarketplace.core.domain.util.onError
import enp.oneroot.farmerMarketplace.core.domain.util.onSuccess
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.core.presentation.utils.DistanceCalculator
import enp.oneroot.farmerMarketplace.core.presentation.utils.NetworkMonitor
import enp.oneroot.farmerMarketplace.crops.domain.CropsRepository
import enp.oneroot.farmerMarketplace.crops.domain.modal.Banana
import enp.oneroot.farmerMarketplace.crops.domain.modal.DryCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import enp.oneroot.farmerMarketplace.crops.domain.modal.Sunflower
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.crops.domain.modal.TenderCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Turmeric
import enp.oneroot.farmerMarketplace.home.data.repository.GetBuyersPaginator
import enp.oneroot.farmerMarketplace.home.domain.HomeRepository
import enp.oneroot.farmerMarketplace.home.domain.modal.Buyer
import enp.oneroot.farmerMarketplace.home.presentation.state.BuyerListState
import enp.oneroot.farmerMarketplace.home.presentation.state.CropState
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropListState
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropState
import enp.oneroot.farmerMarketplace.home.presentation.state.FarmsState
import enp.oneroot.farmerMarketplace.marketPrices.domain.MarketPriceRepository
import enp.oneroot.farmerMarketplace.marketPrices.presentation.state.MarketPriceState
import enp.oneroot.farmerMarketplace.notification.domain.NotificationRepository
import enp.oneroot.farmerMarketplace.notification.presentation.state.BuyerNotiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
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
	private val cropsRepository: CropsRepository,
	private val notificationRepository: NotificationRepository,
	private val lastSessionManager: LastSessionManager,
	private val farmerCoordinateManager: FarmerCoordinateManager,
	private val callsRepository: CallsRepository,
	private val marketPriceRepository: MarketPriceRepository,
	private val networkMonitor: NetworkMonitor
): ViewModel() {
	
	private val TAG = "HomeViewModel"
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	var initialize = MutableStateFlow(true)

	private val _farmerDetails = MutableStateFlow(Farmer())
	val farmerDetails = _farmerDetails
		.onStart {
			getFarmerDetails()
			isFirstSession()
			getFarm()
			showMarketPrice()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(1000L),
			initialValue = Farmer()
		)
	
	fun getFarmerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
			val farmer = homeRepository.getFarmerDetails().first()
			_farmerDetails.update { farmer }
			Log.d(TAG, "getFarmerDetails: ${_farmerDetails.value}")
			Log.d("FarmerDetails", "FarmId: ${_farmerDetails.value.farmId}")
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

	val db = Firebase.firestore
	val docRef = db.collection("ui").document("farmer")

	private val _showMarketPrice = MutableStateFlow(false)
	val showMarketPrice = _showMarketPrice.asStateFlow()

	fun showMarketPrice(){
		docRef.get()
			.addOnSuccessListener { document ->
				if (document != null && document.exists()) {
					_showMarketPrice.update {
                        document.getBoolean("marketPlace") == true
					}
					Log.d("Firestore", "DocumentSnapshot data: ${document.getBoolean("marketPlace")}")

				} else {
					Log.d("Firestore", "No such document")
				}
			}
			.addOnFailureListener { exception ->
				Log.w("Firestore", "Error getting document", exception)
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
	
	private val _farmsState = MutableStateFlow(FarmsState())
	val farmsState = _farmsState.asStateFlow()
	
	private suspend fun getFarm(){
		if (networkMonitor.isConnected.value) {
			_farmsState.update { it.copy(loading = true) }
			cropsRepository
				.getFarm()
				.onSuccess { farm ->
					farm.superCrops.forEach { crop ->
						if (savedCropListState.value.cropList.any { it.cropId == crop.cropId }) {
							cropsRepository.updateCropLocal(superCrop = crop)
						}else {
							addCrop(
								superCrop = crop,
								farmId = farm.farmId
							)
						}
					}
					_farmsState.update {
						it.copy(
							loading = false,
							success = true,
							farm = farm
						)
					}
					val deletedCrops = savedCropListState.value.cropList.filter { crop ->
						farm.superCrops.none { it.cropId == crop.cropId }
					}
					deletedCrops.forEach { crop ->
						deleteCrop(
							cropType = crop.cropType!!,
							cropId = crop.cropId!!
						)
					}
					getSavedCrops()
				}
				.onError {
					_farmsState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private suspend fun addCrop(superCrop: SuperCrop, farmId: String){
		cropsRepository.addCropLocal(
			superCrop = superCrop,
			farmId = farmId,
		)
	}
	
	private val _cropDetail = MutableStateFlow(GetCropState())
	val cropDetailsState = _cropDetail.asStateFlow()

	fun getCropById(cropType: CropTypes, id: String){
		if (!_farmsState.value.loading) {
			viewModelScope.launch(Dispatchers.IO) {
				_cropDetail.value = GetCropState(loading = true)
				val cropDetail = cropsRepository.getCropDetails(cropType, id)
				_cropDetail.update {
					it.copy(
						loading = false,
						success = true,
						crop = cropDetail
					)
				}
				_cropDetail.update {
					it.copy(
						loading = false,
						success = true,
						crop = cropDetail
					)
				}
			}
		}
	}

	private val _priceState = mutableMapOf<CropTypes, MutableStateFlow<BuyerListState>>()
	private val pricePaginators = mutableMapOf<CropTypes, GetBuyersPaginator<Int, Buyer>>()
	
	private val _currentPriceList = MutableStateFlow(BuyerListState())
	val currentPriceList = _currentPriceList.asStateFlow()
	fun getPricesByCrop(cropName: CropTypes): StateFlow<BuyerListState> {
		Log.d(TAG, "Get Prices2.1: ${_priceState[cropName]?.value?.priceList}")
		Log.d(TAG, "Get Prices2.2: ${!_priceState.containsKey(cropName)}")
		if (!_priceState.containsKey(cropName)) {
			_priceState[cropName] = MutableStateFlow(BuyerListState())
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
		Log.d(TAG, "Initialize: $cropName")
		pricePaginators[cropName] = GetBuyersPaginator(
			initialKey = _priceState[cropName]?.value?.page ?: 1,
			onLoadUpdated = { loading ->
				Log.d(TAG, "onLoadUpdated: $loading for $cropName")
				val priceState = _priceState[cropName] ?: return@GetBuyersPaginator
				priceState.update { it.copy(isLoading = loading) }
			},
			onRequest = { nextPage ->
				Log.d(TAG, "onRequest: $cropName")
				_currentPriceList.update { it.copy(isLoading = true) }
				homeRepository.getBuyers(
					cropType = cropName,
					page = nextPage,
					limit = 10
				)
			},
			getNextKey = {
				(_priceState[cropName]?.value?.page ?: 0) + 1
			},
			onResult = { result ->
				Log.d(TAG, "onResult: $result")
				val priceState = _priceState[cropName] ?: return@GetBuyersPaginator
				result
					.onSuccess { items ->
						Log.d(TAG,"loaded data: $items")
						val farmerCoordinates =farmerCoordinateManager.getCoordinates()
						priceState.update { priceState ->
							priceState.copy(
								priceList = ( priceState.priceList + items)
									.distinctBy { it.buyerId }
									.map {
										val distance = DistanceCalculator.haversine(
											farmerCoordinates = farmerCoordinates,
											buyerCoordinates = it.coordinates
										)
										it.copy(
											score = it.setScore(
												farmerCoordinates,
												it.coordinates
											)
										)
									}
									.sortedByDescending { it.score },
								page = priceState.page + 1,
								endReached = items.isEmpty(),
								isLoading = false,
								success = true
							)
						}
						_currentPriceList.value = priceState.value
					}
					.onError { error ->
						priceState.update {
							it.copy(
								error = error.message,
								isLoading = false,
								success = false
							)
						}
						_currentPriceList.value = priceState.value
						
						_events.send(ErrorEvent.Error(error))
					}
			}
		)
	}
	
	fun loadNextPrices(cropName: CropTypes) {
		viewModelScope.launch(Dispatchers.IO) {
			pricePaginators[cropName]?.loadNextItems()
		}
	}
	
	private val _marketPriceState = mutableMapOf<CropTypes, MutableStateFlow<MarketPriceState>>()
	
	private val _currentMarketPriceList = MutableStateFlow(MarketPriceState())
	val currentMarketPriceList = _currentMarketPriceList.asStateFlow()
	fun getMarketPricesByCrop(cropName: CropTypes): StateFlow<MarketPriceState> {
		if (!_marketPriceState.containsKey(cropName)) {
			_marketPriceState[cropName] = MutableStateFlow(MarketPriceState())
			loadMarketPrice(cropName)
		}else {
			_currentMarketPriceList.update {
				it.copy(
					marketList = _marketPriceState[cropName]?.value?.marketList ?: emptyList()
				)
			}
		}
		return _marketPriceState[cropName]!!
	}
	
	fun loadMarketPrice(cropName: CropTypes) {
		viewModelScope.launch(Dispatchers.IO) {
			val stateFlow = _marketPriceState[cropName] ?: return@launch // Ensure non-null
			stateFlow.update { it.copy(loading = true) }
			_currentMarketPriceList.update { it.copy(loading = true) }
			marketPriceRepository
				.fetchMarkets(cropName)
				.onSuccess { marketList ->
					stateFlow.update { state ->
						state.copy(
							loading = false,
							success = true,
							marketList = marketList
						)
					}
					_currentMarketPriceList.update {
						it.copy(
							loading = false,
							success = true,
							marketList = marketList
						)
					} // Update UI state
					Log.d(TAG, "Market Price: ${_currentMarketPriceList.value}")
				}
				.onError {
					stateFlow.update { state ->
						state.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private val _createCropState = MutableStateFlow(CropState())
	val createCropState = _createCropState.asStateFlow()
	fun createCrops(cropType: CropTypes){
		viewModelScope.launch(Dispatchers.IO) {
			_createCropState.update { it.copy(loading = true) }
			val farmId = _farmsState.value.farm.farmId
			Log.d("CreateCrops", " FarmId: $farmId")
			cropsRepository
				.createCrops(
					farmId = farmId!!,
					cropTypes = cropType
				)
				.onSuccess {
					var cropList = _savedCropListState.value.cropList
						.map { CropHelper.getCropName(it.cropType!!) }
						.toMutableList()
					cropList.add(CropHelper.getCropName(cropType))
					cropsRepository.updateCropsInUser(
						crops = cropList,
						id = farmerDetails.value.farmerId!!
					)
					getSavedCrops()
					_createCropState.update {
						it.copy(
							loading = false,
							success = true
						)
					}
				}
				.onError {
					_createCropState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private val _deleteCropState = MutableStateFlow(CropState())
	val deleteCropState = _deleteCropState.asStateFlow()
	fun deleteCrop(cropType: CropTypes, cropId: String){
		viewModelScope.launch(Dispatchers.IO) {
			_deleteCropState.update { it.copy(loading = true) }
			cropsRepository
				.deleteCrop(
					cropType = cropType,
					cropId = cropId,
				)
				.onSuccess {
					var cropList = _savedCropListState.value.cropList
						.map { CropHelper.getCropName(it.cropType!!) }
						.toMutableList()
					cropList.add(CropHelper.getCropName(cropType))
					cropsRepository.updateCropsInUser(
						crops = cropList,
						id = farmerDetails.value.farmerId!!
					)
					getSavedCrops()
					_deleteCropState.update {
						it.copy(
							loading = false,
							success = true
						)
					}
				}
				.onError {
					getSavedCrops()
					_deleteCropState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private val _updateCropState = MutableStateFlow(CropState())
	val updateCropState = _updateCropState.asStateFlow()
	fun updateCrop(superCrop: SuperCrop){
		viewModelScope.launch(Dispatchers.IO){
			Log.d(TAG, "updateCrop: $superCrop")
			_updateCropState.update { it.copy(loading = true) }
			cropsRepository
				.updateCrop(superCrop)
				.onSuccess {
//					getSavedCrops()
					if (_cropDetail.value.crop?.isReadyToHarvest != superCrop.isReadyToHarvest){
						Log.d("CropRepo", "createHarvestHistory: ${superCrop.cropType}")
						cropsRepository
							.createHarvestHistory(
								crop = superCrop.cropType,
								cropId = superCrop.cropId,
								rth = superCrop.isReadyToHarvest
							)
					}
					getCropById(
						cropType = superCrop.cropType,
						id = superCrop.cropId
					)
					_savedCropListState.update { currentState ->
						val updatedCropList = currentState.cropList.map { crop ->
							if (crop.cropId == superCrop.cropId) {
								crop.copy(
									cropType = superCrop.cropType,
									isReadyToHarvest = superCrop.isReadyToHarvest,
								)
							} else {
								crop
							}
						}
						currentState.copy(cropList = updatedCropList)
					}
					_updateCropState.update {
						it.copy(
							loading = false,
							success = true
						)
					}
				}
				.onError {
					_updateCropState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	fun clearCropState(){
		_updateCropState.update {
			it.copy(
				loading = false,
				success = false
			)
		}
	}

	fun confirmRTH(
		readyInDays: Int,
		cropType: CropTypes,
	){
		val cropId = savedCropListState.value.cropList.find { it.cropType == cropType }!!.cropId
		getCropById(cropType, cropId!!)
		var crop = cropDetailsState.value.crop!!
		when (crop) {
			is Banana -> {
				if (readyInDays > 0) {
					crop.copy(
						nextHarvestDate = DateCalculator.addDaysToToday(readyInDays.toLong())
					)
				}else {
					crop.copy(
						isReadyToHarvest = true,
					)
				}
			}

			is TenderCoconut -> {
				if (readyInDays > 0) {
					crop.copy(
						nextHarvestDate = DateCalculator.addDaysToToday(readyInDays.toLong())
					)
				}else {
					crop.copy(
						isReadyToHarvest = true,
					)
				}
			}

			is DryCoconut -> {
				if (readyInDays > 0) {
					crop.copy(
						nextHarvestDate = DateCalculator.addDaysToToday(readyInDays.toLong())
					)
				}else {
					crop.copy(
						isReadyToHarvest = true,
					)
				}
			}

			is Turmeric -> {
				if (readyInDays > 0) {
					crop.copy(
						nextHarvestDate = DateCalculator.addDaysToToday(readyInDays.toLong())
					)
				}else {
					crop.copy(
						isReadyToHarvest = true,
					)
				}
			}

			is Maize -> {
				if (readyInDays > 0) {
					crop.copy(
						nextHarvestDate = DateCalculator.addDaysToToday(readyInDays.toLong())
					)
				}else {
					crop.copy(
						isReadyToHarvest = true,
					)
				}
			}

			is Sunflower -> {
				if (readyInDays > 0) {
					crop.copy(
						nextHarvestDate = DateCalculator.addDaysToToday(readyInDays.toLong())
					)
				}else {
					crop.copy(
						isReadyToHarvest = true,
					)
				}
			}
		}
		updateCrop(crop)
	}

	private val _callState = MutableStateFlow(CreateCallState())
	val callState = _callState.asStateFlow()
	fun initiateCall(
		cropType: CropTypes,
		toId: String,
		cropId: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_callState.update { it.copy(loading = true) }
			Log.d("homeVm", "createCall: $cropType")
			getServiceNum(
				toId = toId,
				cropType = cropType,
				cropId = cropId,
			)
		}
	}

	private val _serviceCallState = MutableStateFlow(ServiceNumState())
	private fun getServiceNum(
		cropType: CropTypes,
		toId: String,
		cropId: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_serviceCallState.update { it.copy(loading = true) }
			callsRepository
				.getServiceNumber()
				.onSuccess { number ->
					_serviceCallState.update {
						it.copy(
							loading = false,
							success = true,
							data = number
						)
					}
					createCall(
						toId = toId,
						cropType = cropType,
						cropId = cropId,
						serviceNumState = number
					)
				}
				.onError {
					_serviceCallState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}

	fun clearCallState(){
		_serviceCallState.update {
			it.copy(
				loading = false,
				success = false,
				data = ""
			)
		}
		_callState.update {
			it.copy(
				loading = false,
				success = false,
				phoneNumber = ""
			)
		}
	}

	private fun createCall(
		toId: String,
		cropType: CropTypes,
		cropId: String,
		serviceNumState: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			callsRepository
				.createCall(
					fromId = _farmerDetails.value.farmerId!!,
					toId = toId,
					cropType = cropType,
					cropId = cropId,
					serviceNumber = serviceNumState
				)
				.onSuccess {call ->
					_callState.update {
						it.copy(
							loading = false,
							success = true,
							phoneNumber = serviceNumState
						)
					}
				}
				.onError {
					_callState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
	
	private val _buyerRecommendationState = MutableStateFlow(BuyerNotiState())
	val buyerRecommendationState = _buyerRecommendationState.asStateFlow()
	fun getBuyerRecommendation(buyerId: String) {
		viewModelScope.launch(Dispatchers.IO) {
			_buyerRecommendationState.update { it.copy(loading = true) }
			notificationRepository
				.getBuyer(buyerId = buyerId)
				.onSuccess {buyer ->
					_buyerRecommendationState.update {
						it.copy(
							loading = false,
							success = true,
							data = buyer,
						)
					}
					Log.d("HomeVM", "DeepLink(Buyer): ${buyerRecommendationState.value}")
				}
				.onError {
					_buyerRecommendationState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
}