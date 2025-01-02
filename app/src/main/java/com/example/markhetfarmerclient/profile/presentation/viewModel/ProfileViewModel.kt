package com.example.markhetfarmerclient.profile.presentation.viewModel

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetfarmerclient.core.data.local.TokenManager
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.ErrorEvent
import com.example.markhetfarmerclient.core.domain.util.onError
import com.example.markhetfarmerclient.core.domain.util.onSuccess
import com.example.markhetfarmerclient.core.presentation.utils.ChatHelper
import com.example.markhetfarmerclient.priceControl.domain.PriceRepository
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
	private val priceRepository: PriceRepository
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
			profileRepository.getBuyerDetails().collect { buyer ->
				farmerFlow.value = buyer
			}
			Log.d(TAG, "getBuyerDetails: ${farmerFlow.value}")
		}
	}
	
	private val _updatePhoneNumber = MutableStateFlow(UpdateDetailState())
	val updatePhoneNumber = _updatePhoneNumber.asStateFlow()
	fun updateMobileNumber(mobileNumber: String){
		if (farmerFlow.value?.mobileNumber != mobileNumber) {
			viewModelScope.launch(Dispatchers.IO)  {
				_updatePhoneNumber.update { it.copy(loading = true) }
				profileRepository
					.updateMobileNumber(mobileNumber)
					.onSuccess {
						_updatePhoneNumber.update {
							it.copy(
								success = true,
								loading = false
							)
						}
					}
					.onError {
						_updatePhoneNumber.update {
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
	
	private val _updatePrice = MutableStateFlow(UpdateDetailState())
	val updatePrice = _updatePrice.asStateFlow()
	fun updatePrice(price: Double, variety: String){
		viewModelScope.launch(Dispatchers.IO)  {
			val storedPrice = priceRepository.getPriceByVariety(variety)
			if (storedPrice == null){
				priceRepository
					.createDailyPrice(variety, variety, price)
					.onSuccess {
						_updatePrice.update {
							it.copy(
								success = true,
								loading = false
							)
						}
					}
					.onError {
						_updatePrice.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						Log.d(TAG, "SendOtp: Error")
					}
			} else {
				priceRepository
					.updatePrice(storedPrice.id, price)
					.onSuccess {
						_updatePrice.update {
							it.copy(
								success = true,
								loading = false
							)
						}
					}
					.onError {
						_updatePrice.update {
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
	
	private val _updateLanguage = MutableStateFlow(UpdateDetailState())
	val updateLanguage = _updateLanguage.asStateFlow()
	fun updateLanguage(language: String){
		if (farmerFlow.value?.language != language) {
			viewModelScope.launch(Dispatchers.IO)  {
				_updateLanguage.update { it.copy(loading = true) }
				profileRepository
					.updateLanguage(language)
					.onSuccess {
						_updatePhoneNumber.update {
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
					userId = farmerFlow.value?.id!!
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
}