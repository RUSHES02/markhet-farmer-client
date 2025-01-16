package com.example.markhetfarmerclient.calls.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.markhetfarmerclient.calls.presentation.state.CallRecordState
import com.example.markhetfarmerclient.calls.presentation.state.CreateCallState
import com.example.markhetfarmerclient.calls.presentation.state.ServiceNumState
import com.example.markhetfarmerclient.calls.data.repository.GetCallPaginator
import com.example.markhetfarmerclient.calls.domain.CallsRepository
import com.example.markhetfarmerclient.calls.domain.modal.Call
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.onError
import com.example.markhetfarmerclient.core.domain.util.onSuccess
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.profile.domain.ProfileRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.plus

class CallsViewModel(
	private val callsRepository: CallsRepository,
	private val profileRepository: ProfileRepository
): ViewModel() {
	
	private val TAG = "CallsVM"
	
	private val _buyerFlow = MutableStateFlow(Farmer())
	fun getBuyerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
			_buyerFlow.value = profileRepository.getFarmerDetails().first()
		}
	}
	
	private val _callRecordState = MutableStateFlow(CallRecordState())
	val callRecordState = _callRecordState
		.onStart {
			getCallRecords()
			getBuyerDetails()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000L),
			initialValue = CallRecordState()
		)
	
	
	private val paginator: GetCallPaginator<Int, Call<SuperCrop>> = GetCallPaginator(
		initialKey = _callRecordState.value.page,
		onLoadUpdated = { loading ->
			_callRecordState.update { it.copy(isLoading = loading)}
		},
		onRequest = { nextPage ->
			callsRepository.getCallRecords(nextPage, 10) as Result<List<Call<SuperCrop>>, NetworkError>
		},
		getNextKey = {
			_callRecordState.value.page + 1
		},
		onResult = { result ->
			result
				.onSuccess { items ->
					_callRecordState.update {
						
						it.copy(
							calls = (_callRecordState.value.calls + it.calls),
							page = _callRecordState.value.page + 1,
							endReached = items.isEmpty(),
							isLoading = false,
							success = true
						)
					}
				}
				.onError { error ->
					_callRecordState.update {
						it.copy(
							error = error.message,
							isLoading = false,
							success = false
						)
					}
				}
		}
	)
	
	fun getCallRecords(){
		viewModelScope.launch(Dispatchers.IO){
			paginator.loadNextItems()
		}
	}
	
	private val _callState = MutableStateFlow(CreateCallState())
	fun createCall(
		toId: String,
		cropType: CropTypes,
		cropId: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			_callState.update { it.copy(loading = true) }
			callsRepository
				.createCall(
					fromId = _buyerFlow.value.farmerId!!,
					toId = toId,
					cropType = cropType,
					cropId = cropId
				)
				.onSuccess {call ->
					_callState.update {
						it.copy(
							loading = false,
							success = true,
							data = call
						)
					}
					getServiceNum()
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
	
	private val _serviceCallState = MutableStateFlow(ServiceNumState())
	val serviceCallState = _serviceCallState.asStateFlow()
	private fun getServiceNum(){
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
	
	fun clearServiceState(){
		_serviceCallState.update {
			it.copy(
				loading = false,
				success = false,
				data = ""
			)
		}
	}
}