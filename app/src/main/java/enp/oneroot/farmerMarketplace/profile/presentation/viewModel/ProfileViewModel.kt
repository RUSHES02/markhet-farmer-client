package enp.oneroot.farmerMarketplace.profile.presentation.viewModel

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.farmerMarketplace.core.data.local.TokenManager
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.ErrorEvent
import enp.oneroot.farmerMarketplace.core.domain.util.onError
import enp.oneroot.farmerMarketplace.core.domain.util.onSuccess
import enp.oneroot.farmerMarketplace.core.presentation.utils.ChatHelper
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper
import enp.oneroot.farmerMarketplace.crops.domain.CropsRepository
import enp.oneroot.farmerMarketplace.home.presentation.state.CropState
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropListState
import enp.oneroot.farmerMarketplace.profile.domain.ProfileRepository
import enp.oneroot.farmerMarketplace.profile.presentation.state.LogoutState
import enp.oneroot.farmerMarketplace.profile.presentation.state.UpdateDetailState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
	private val profileRepository: ProfileRepository,
	private val tokenManager: TokenManager,
	private val cropsRepository: CropsRepository,
): ViewModel() {
	
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	var farmerFlow = mutableStateOf<Farmer?>(null)
		private set
	
//	init {
//		// Collect the flow from repository and update the state
//		getBuyerDetails()
//	}
	
	fun getBuyerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
			profileRepository.getFarmerDetails().collect { farmer ->
				farmerFlow.value = farmer
			}
		}
	}
	
	private val _updateLanguage = MutableStateFlow(UpdateDetailState())
	val updateLanguage = _updateLanguage.asStateFlow()
	fun updateLanguage(language: String){
		if (farmerFlow.value?.language != language) {
			viewModelScope.launch(Dispatchers.IO)  {
				_updateLanguage.update { it.copy(loading = true) }
				profileRepository
					.updateLanguage(language)
					.onSuccess {
						_updateLanguage.update {
							it.copy(
								success = true,
								loading = false
							)
						}
						clearLanguageState()
					}
					.onError {
						_updateLanguage.update {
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
	
	private fun clearLanguageState(){
		_updateLanguage.update {
			it.copy(
				loading = true,
				success = false,
			)
		}
	}
	
	private val _logoutState = MutableStateFlow(LogoutState())
	val logoutState = _logoutState.asStateFlow()
	fun logout(context: Context) {
		viewModelScope.launch(Dispatchers.IO) {
			tokenManager.clearToken()
			_logoutState.update { it.copy(loading = true) }
			var deviceId = ChatHelper.getAndroidId(context)
			profileRepository
				.logoutUser(
					deviceId = deviceId,
					userId = farmerFlow.value?.farmerId!!
				)
				.onSuccess {
					_logoutState.update { it.copy(
						loading = false,
						success = true
					) }
				}
				.onError {
					_logoutState.update { it.copy(
						loading = false,
						success = false
					) }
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
		}
	}
	
	private val _createCropState = MutableStateFlow(CropState())
	val createCropState = _createCropState.asStateFlow()
	fun createCrops(cropType: CropTypes){
		viewModelScope.launch(Dispatchers.IO) {
			_createCropState.update { it.copy(loading = true) }
			val farmId = farmerFlow.value!!.farmId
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
						id = farmerFlow.let { it.value?.farmerId!! }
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
					cropList.remove(CropHelper.getCropName(cropType))
					cropsRepository.updateCropsInUser(
						crops = cropList,
						id = farmerFlow.let { it.value?.farmerId!! }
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
					_deleteCropState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}
}