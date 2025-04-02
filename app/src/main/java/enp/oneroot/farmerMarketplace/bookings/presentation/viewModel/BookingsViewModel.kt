package enp.oneroot.farmerMarketplace.bookings.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import enp.oneroot.farmerMarketplace.bookings.domain.BookingsRepository
import enp.oneroot.farmerMarketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.farmerMarketplace.bookings.presentation.state.BookingListState
import enp.oneroot.farmerMarketplace.bookings.presentation.state.BookingState
import enp.oneroot.farmerMarketplace.calls.domain.CallsRepository
import enp.oneroot.farmerMarketplace.calls.presentation.state.CreateCallState
import enp.oneroot.farmerMarketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.domain.util.onError
import enp.oneroot.farmerMarketplace.core.domain.util.onSuccess
import enp.oneroot.farmerMarketplace.crops.domain.CropsRepository
import enp.oneroot.farmerMarketplace.home.domain.HomeRepository
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropListState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.onSuccess

class BookingsViewModel(
	private val bookingsRepository: BookingsRepository,
	private val homeRepository: HomeRepository,
	private val cropsRepository: CropsRepository,
	private val callsRepository: CallsRepository
): ViewModel() {

	private val _farmerDetails = MutableStateFlow(Farmer())
	val farmerDetails = _farmerDetails.asStateFlow()

	fun getFarmerDetails() {
		viewModelScope.launch(Dispatchers.IO) {
			_farmerDetails.value = homeRepository.getFarmerDetails().first()
		}
	}

	private val _savedCropListState = MutableStateFlow(GetCropListState())
	val savedCropListState = _savedCropListState
		.onStart {
			getFarmerDetails()
			getSavedCrops()
		}
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(1000L),
			initialValue = GetCropListState()
		)

	fun getSavedCrops() {
		viewModelScope.launch(Dispatchers.IO) {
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

	private val _bookingsListState = mutableMapOf<CropTypes, MutableStateFlow<BookingListState>>()
	val currentBookingList = MutableStateFlow(BookingListState())
	fun getBookingsByCrop(cropType: CropTypes) {
		if (!_bookingsListState.containsKey(cropType)) {
			_bookingsListState[cropType] = MutableStateFlow(BookingListState())
			fetchBookingsByCrop(cropType)
		}
		currentBookingList.update {
			it.copy(
				bookingsList = _bookingsListState[cropType]?.value?.bookingsList ?: emptyList()
			)
		}
	}

	fun fetchBookingsByCrop(cropType: CropTypes) {
		viewModelScope.launch(Dispatchers.IO) {
			currentBookingList.update { it.copy(loading = true) }
			bookingsRepository
				.getBookingsByCrop(cropType)
				.onSuccess { result ->
					val bookingListState = _bookingsListState[cropType] ?: return@onSuccess
					bookingListState.update {
						it.copy(
							loading = false,
							success = true,
							bookingsList = it.bookingsList + result
								.distinctBy { it.reservationId }
								.sortedByDescending { it.reservationDate }
						)
					}
					currentBookingList.update {
						it.copy(
							loading = false,
							success = true,
							bookingsList = bookingListState.value.bookingsList
						)
					}
				}
				.onError {
					currentBookingList.update {
						it.copy(
							loading = false,
							success = false,
							bookingsList = emptyList()
						)
					}
				}
		}
	}

	private val _updateReservationState = MutableStateFlow(BookingState())
	val updateReservationState = _updateReservationState.asStateFlow()
	fun updateReservationStatus(reservationId: String, status: BookingStatus) {
		viewModelScope.launch(Dispatchers.IO) {
			_updateReservationState.update { it.copy(loading = true) }
			bookingsRepository
				.updateBooking(
					reservationId = reservationId,
					status = status
				)
				.onSuccess { booking ->
					_updateReservationState.update {
						it.copy(
							loading = false,
							success = true,
							data = booking,
							status = status
						)
					}
					fetchBookingsByCrop(booking.cropType!!)
				}
				.onError {
					_updateReservationState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
				}
		}
	}

	private val _callState = MutableStateFlow(CreateCallState())
	val callState = _callState.asStateFlow()
	fun initiateCall(
		cropType: CropTypes,
		toId: String,
		cropId: String
	) {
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
	) {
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

	fun clearCallState() {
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
				.onSuccess { call ->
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