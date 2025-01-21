package com.example.markhetfarmerclient.profile.presentation.viewModel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetfarmerclient.core.data.local.TokenManager
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.ErrorEvent
import com.example.markhetfarmerclient.core.domain.util.onError
import com.example.markhetfarmerclient.core.domain.util.onSuccess
import com.example.markhetfarmerclient.core.presentation.utils.ChatHelper
import com.example.markhetfarmerclient.crops.domain.CropsRepository
import com.example.markhetfarmerclient.home.presentation.state.CropState
import com.example.markhetfarmerclient.home.presentation.state.GetCropListState
import com.example.markhetfarmerclient.profile.domain.ProfileRepository
import com.example.markhetfarmerclient.profile.presentation.state.LogoutState
import com.example.markhetfarmerclient.profile.presentation.state.UpdateDetailState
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
	
	private val TAG = "ProfileVM"
	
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
			profileRepository.getFarmerDetails().collect { buyer ->
				farmerFlow.value = buyer
			}
			Log.d(TAG, "getBuyerDetails: ${farmerFlow.value}")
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
					}
					.onError {
						_updateLanguage.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d(TAG, "SendOtp: Error")
					}
			}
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
					Log.d(TAG, "logout: Success")
					_logoutState.update { it.copy(
						loading = false,
						success = true
					) }
				}
				.onError {
					Log.d(TAG, "logout: $it")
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
			Log.d(TAG, "CropList: ${_savedCropListState.value}")
		}
	}
	
	private val _createCropState = MutableStateFlow(CropState())
	val createCropState = _createCropState.asStateFlow()
	fun createCrops(cropType: CropTypes){
		viewModelScope.launch(Dispatchers.IO) {
			_createCropState.update { it.copy(loading = true) }
			val farmId = farmerFlow.value!!.farmId
			Log.d(TAG, " Farm Id: $farmId")
			cropsRepository
				.createCrops(
					farmId = farmId!!,
					cropTypes = cropType
				)
				.onSuccess {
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
					cropId = cropId
				)
				.onSuccess {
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