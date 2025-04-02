package enp.oneroot.farmerMarketplace.calls.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.farmerMarketplace.calls.data.repository.GetCallPaginator
import enp.oneroot.farmerMarketplace.calls.domain.CallsRepository
import enp.oneroot.farmerMarketplace.calls.domain.modal.Call
import enp.oneroot.farmerMarketplace.calls.presentation.state.CallRecordState
import enp.oneroot.farmerMarketplace.calls.presentation.state.CreateCallState
import enp.oneroot.farmerMarketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.onError
import enp.oneroot.farmerMarketplace.core.domain.util.onSuccess
import enp.oneroot.farmerMarketplace.profile.domain.ProfileRepository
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
import kotlin.onSuccess

class CallsViewModel(
	private val callsRepository: CallsRepository,
	private val profileRepository: ProfileRepository
): ViewModel() {
	private val _farmerFlow = MutableStateFlow(Farmer())
	fun getFarmerDetails(){
		viewModelScope.launch(Dispatchers.IO) {
			_farmerFlow.value = profileRepository.getFarmerDetails().first()
		}
	}
	
	private val _callRecordState = MutableStateFlow(CallRecordState())
	val callRecordState = _callRecordState
		.onStart {
			getCallRecords()
			getFarmerDetails()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000L),
			initialValue = CallRecordState()
		)
	
	
	private val paginator: GetCallPaginator<Int, Call> = GetCallPaginator(
		initialKey = _callRecordState.value.page,
		onLoadUpdated = { loading ->
			_callRecordState.update { it.copy(isLoading = loading)}
		},
		onRequest = { nextPage ->
			callsRepository.getCallRecords(nextPage, 10) as Result<List<Call>, NetworkError>
		},
		getNextKey = {
			_callRecordState.value.page + 1
		},
		onResult = { result ->
			result
				.onSuccess { items ->
					_callRecordState.update {
						it.copy(
							calls = (_callRecordState.value.calls + items),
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
	
	fun refreshCallRecords() {
		viewModelScope.launch(Dispatchers.IO) {
			_callRecordState.update { it.copy(calls = emptyList()) }
			paginator.reset()
			paginator.loadNextItems()
		}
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
					fromId = _farmerFlow.value.farmerId!!,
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
}