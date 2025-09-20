package enp.oneroot.farmerMarketplace.authentication.presentation.viewModel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.PincodeInfo
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.farmerMarketplace.authentication.presentation.state.LocationListState
import enp.oneroot.farmerMarketplace.authentication.presentation.state.OnBoardingUserSate
import enp.oneroot.farmerMarketplace.authentication.presentation.state.OtpState
import enp.oneroot.farmerMarketplace.authentication.presentation.state.SendOtpState
import enp.oneroot.farmerMarketplace.core.data.local.FarmerCoordinateManager
import enp.oneroot.farmerMarketplace.core.data.local.TokenManager
import enp.oneroot.farmerMarketplace.core.domain.util.ErrorEvent
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.onError
import enp.oneroot.farmerMarketplace.core.domain.util.onSuccess
import enp.oneroot.farmerMarketplace.core.presentation.utils.ChatHelper
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType
import enp.oneroot.farmerMarketplace.crops.domain.CropsRepository
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.File
import kotlin.onSuccess

class AuthenticationViewModel(
	private val authenticationRepository: AuthenticationRepository,
	private val cropsRepository: CropsRepository,
	private val tokenManager: TokenManager,
	private val coordinateManager: FarmerCoordinateManager,
	private val mixpanel: MixpanelAPI,
	private val cleverTap: CleverTapAPI
): ViewModel() {
//	private var client: StreamVideo? = null
	
	private val _events = Channel<ErrorEvent>()
	val events = _events.receiveAsFlow()
	
	private val _state = MutableStateFlow(OtpState())
	val state = _state.asStateFlow()
	
	private fun enterNumber(number: Int?, index: Int) {
		val newCode = state.value.code.mapIndexed { currentIndex, currentNumber ->
			if(currentIndex == index) {
				number
			} else {
				currentNumber
			}
		}
		val wasNumberRemoved = number == null
		_state.update { it.copy(
			code = newCode,
			focusedIndex = if(wasNumberRemoved || it.code.getOrNull(index) != null) {
				it.focusedIndex
			} else {
				getNextFocusedTextFieldIndex(
					currentCode = it.code,
					currentFocusedIndex = it.focusedIndex
				)
			},
			isValid = if(newCode.none { it == null }) {
				_sendOtpState.value.success
			} else null
		) }
	}
	
	private fun getPreviousFocusedIndex(currentIndex: Int?): Int? {
		return currentIndex?.minus(1)?.coerceAtLeast(0)
	}
	
	private fun getNextFocusedTextFieldIndex(
		currentCode: List<Int?>,
		currentFocusedIndex: Int?
	): Int? {
		if(currentFocusedIndex == null) {
			return null
		}
		
		if(currentFocusedIndex == 3) {
			return currentFocusedIndex
		}
		
		return getFirstEmptyFieldIndexAfterFocusedIndex(
			code = currentCode,
			currentFocusedIndex = currentFocusedIndex
		)
	}
	
	private fun getFirstEmptyFieldIndexAfterFocusedIndex(
		code: List<Int?>,
		currentFocusedIndex: Int
	): Int {
		code.forEachIndexed { index, number ->
			if(index <= currentFocusedIndex) {
				return@forEachIndexed
			}
			if(number == null) {
				return index
			}
		}
		return currentFocusedIndex
	}

	private val _isOtpLoading = MutableStateFlow(false)
	val isOtpLoading = _isOtpLoading.asStateFlow()

	// MutableStateFlow to hold the OTP sending state
	private val _sendOtpState = MutableStateFlow(SendOtpState())
	val sendOtpState = _sendOtpState.asStateFlow()

	/**
	 * Sends a One-Time Password (OTP) to the specified mobile number.
	 *
	 * This function initiates a network request to send an OTP to the provided `mobileNumber`.
	 * It manages the state of the operation, including loading, success, and failure,
	 * and updates the `_sendOtpState` accordingly.  It also emits an error event if the
	 * OTP sending process fails.
	 *
	 * @param mobileNumber The mobile number to which the OTP should be sent. Must be a valid mobile number string.
	 * @throws IllegalArgumentException if the mobileNumber is empty or invalid (implementation specific validation).
	 * @see authenticationRepository.sendOtp for the underlying network operation details.
	 * @see _sendOtpState for the state management of this operation.
	 * @see _events for the error event emission.
	 * @see ErrorEvent for the type of error event emitted.
	 */
	fun sendOtp(mobileNumber: String) {
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			// Update state to indicate loading
			_sendOtpState.update { it.copy(loading = true) }
			authenticationRepository.sendOtp(mobileNumber = mobileNumber)
				.onSuccess { result ->
					// If OTP is successfully sent, update state with the result
					_sendOtpState.update {
						it.copy(
							loading = false,  // Stop loading
							data = result,    // Store received data
							success = true    // Mark as successful
						)
					}
				}
				.onError { error ->
					// If there's an error, reset data and indicate failure
					_sendOtpState.update {
						it.copy(
							loading = false,  // Stop loading
							success = false,  // Mark as failed
							data = SendOtp()  // Reset data
						)
					}
					// Send error event for UI to handle (e.g., show a toast)
					_events.send(ErrorEvent.Error(error))
				}
		}
	}

	/**
	 * Clears the current state of the OTP sending process.
	 *
	 * This function resets the `loading` and `success` flags within the `_sendOtpState`
	 * to their initial states. Specifically:
	 *  - `loading` is set to `false`, indicating that no OTP sending operation is currently in progress.
	 *  - `success` is set to `false`, indicating that the previous OTP sending operation (if any) was not successful or has been reset.
	 *
	 * This function is typically called when:
	 *  - The user navigates away from the OTP sending screen.
	 *  - An error occurs during the OTP sending process and the state needs to be reset.
	 *  - The user initiates a new OTP sending process.
	 *
	 * By clearing the state, we ensure that the UI reflects the correct status of the OTP sending process and
	 * avoid potential inconsistencies or unexpected behavior.
	 */
	fun clearOTPState() {
		_sendOtpState.update {
			it.copy(
				loading = false,  // Ensure loading is false
				success = false   // Reset success flag
			)
		}
	}
	
	private val _pincodeInfoList = MutableStateFlow<List<PincodeInfo>>(emptyList())
	val pincodeInfoList: StateFlow<List<PincodeInfo>> = _pincodeInfoList
	
	private val _onBoardingUserState = MutableStateFlow(OnBoardingUserSate())
	val onBoardingUserState = _onBoardingUserState.asStateFlow()
	fun saveLanguage(lang: String){
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					language = lang,
				)
			)
		}
	}
	
	fun saveMobileNumber(
		mobileNumber: String
	){
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					mobileNumber = mobileNumber
				)
			)
		}
	}

	private val _statesList = MutableStateFlow<LocationListState>(LocationListState())
	val statesList: StateFlow<LocationListState> = _statesList

	fun getStates(){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_statesList.update { it.copy(loading = true) }
			authenticationRepository
				.getStates()
				.onSuccess { states ->
					// if the info is fetched successfully, update the state with the result
					_statesList.update {
						it.copy(
							loading = false,
							success = true,
							data = states
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_statesList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _districtList = MutableStateFlow<LocationListState>(LocationListState())
	val districtList: StateFlow<LocationListState> = _districtList

	fun getDistricts(state: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_districtList.update { it.copy(loading = true) }
			authenticationRepository
				.getDistricts(state = state)
				.onSuccess { districts ->
					// if the info is fetched successfully, update the state with the result
					_districtList.update {
						it.copy(
							loading = false,
							success = true,
							data = districts
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_districtList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _taluksList = MutableStateFlow<LocationListState>(LocationListState())
	val taluksList: StateFlow<LocationListState> = _taluksList

	fun getTaluks(state: String, district: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_taluksList.update { it.copy(loading = true) }
			authenticationRepository
				.getTaluks(state = state, district = district)
				.onSuccess { taluks ->
					// if the info is fetched successfully, update the state with the result
					_taluksList.update {
						it.copy(
							loading = false,
							success = true,
							data = taluks
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_taluksList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _villagesList = MutableStateFlow<LocationListState>(LocationListState())
	val villagesList: StateFlow<LocationListState> = _villagesList

	fun getVillages(state: String, district: String, taluk: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			_villagesList.update { it.copy(loading = true) }
			authenticationRepository
				.getVillages(state = state, district = district, taluk = taluk)
				.onSuccess { villages ->
					// if the info is fetched successfully, update the state with the result
					_villagesList.update {
						it.copy(
							loading = false,
							success = true,
							data = villages
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_villagesList.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	private val _pincodeState = MutableStateFlow<LocationListState>(LocationListState())
	val pincodeState: StateFlow<LocationListState> = _pincodeState

	fun getPincode(state: String, district: String, taluk: String, village: String){
		viewModelScope.launch(Dispatchers.IO) { // Runs on IO thread for network call
			authenticationRepository
				.getPincode(state = state, district = district, taluk = taluk, village = village)
				.onSuccess { pincode ->
					// if the info is fetched successfully, update the state with the result
					_pincodeState.update {
						it.copy(
							loading = false,
							success = false,
							data = listOf(pincode)
						)
					}
				}
				.onError {
					// If there's an error, reset data and indicate failure
					_pincodeState.update {
						it.copy(
							loading = false,
							success = false,
							data = emptyList()
						)
					}
				}
		}
	}

	fun saveQ1details(
		name: String,
		state: String,
		district: String,
		taluk: String,
		village: String,
		profileImage: File? = null
	) {
		// Update the onboarding user state with the new details
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					name = name,
					state = state,
					taluk = taluk,
					district = district,
					village = village,
//					pincode = pincodeState.value.data[0],
					profileImage = profileImage
				)
			)
		}
//		Log.d("AuthenticationViewModel", "saveQ1details: ${pincodeState.value.data[0]}")
	}

	fun saveQ2Details(
		cropList: List<String>
	){
		// Update the onboarding user state with the new details
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					crops = cropList
				)
			)
		}
		signUpUser()
	}


	private val _authenticationState = MutableStateFlow(AuthenticationState())
	val authenticationState = _authenticationState.asStateFlow()
	fun checkUser(
		context: Context,
		otp: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			// Update the state to indicate loading
			_authenticationState.update { it.copy(loading = true) }
			// Retrieve FCM token and device ID
			val fcmToken = ChatHelper.getFcmToken()
			val deviceId = ChatHelper.getAndroidId(context)

			_onBoardingUserState.value.user.let { loginUser ->
				authenticationRepository
					.loginUser(
						mobileNumber = loginUser.mobileNumber,
						otp = otp.toString(),
						deviceId = deviceId
//						deviceId = "redmi_6Pro"
					)
					.onSuccess { auth ->
						// if the check is done successfully, updates the states
						//save the device id
						Log.d("checkUser", "vm success: $auth")
						_onBoardingUserState.update {
							it.copy(
								user = it.user.copy(
									deviceId = deviceId,
								)
							)
						}

						if (auth.status != 404) { //if the user is already registered
							loginUser(
								auth = auth,
								fcmToken = fcmToken
							)
						}else{
							_authenticationState.update {// if the user is not registered
								it.copy(
									loading = false,
									success = false,
									auth = auth,
									state = auth.status
								)
							}
						}
					}
					.onError { error ->
						Log.d("checkUser", "vm error: $error")
//						_events.send(ErrorEvent.Error(error))
						// If there's an error, reset data and indicate failure
						_authenticationState.update {
							it.copy(
								loading = false,
								success = false,
								error = error.message
							)
						}
						_events.send(ErrorEvent.Error(error))
					}
			}
		}
	}
	
	private fun loginUser(auth: Auth, fcmToken: String) {
		viewModelScope.launch(Dispatchers.IO) {
			//save the access tokens
			withContext(Dispatchers.IO) {
				
				tokenManager.saveAccessTokens(
					accessToken = auth.accessToken!!,
					refreshToken = auth.refreshToken!!
				)
				tokenManager.saveFcmToken(fcmToken)
			}
			//save the crop selected by the buyer
			//
            getCoordinates("${onBoardingUserState.value.user.state!!}, ${auth.farmer.district!!}, ${auth.farmer.taluk!!}, ${auth.farmer.taluk!!}, ${auth.farmer.village}")
//			priceRepository.getDailyPrice()
			_authenticationState.update {
				it.copy(
					auth = auth,
				)
			}
			updateFcmToken(
				farmerId = auth.farmer.farmerId!!,
				fcmToken = fcmToken
			)
			saveUser()
			mixpanel.identify(auth.farmer.farmerId, true)
			mixpanel.people.set("name", auth.farmer.name)
			mixpanel.people.set("mobileNumber", auth.farmer.mobileNumber)
			mixpanel.people.set("village", auth.farmer.village)
			mixpanel.people.set("language", auth.farmer.language)
			auth.farmer.let { farmer ->
				cleverTap.onUserLogin(mapOf(
					"UserType" to "FARMER",
					"UserId" to farmer.farmerId,
					"UserName" to farmer.name,
					"MobileNumber" to farmer.mobileNumber,
					"Village" to farmer.village,
					"Pincode" to farmer.pincode,
					"District" to farmer.district,
					"Taluk" to farmer.taluk,
					"Language" to farmer.language
				))
			}
			_authenticationState.update {
				it.copy(
					loading = false,
					success = true,
					state = auth.status
				)
			}
		}
	}

	fun signUpUser() {
		viewModelScope.launch(Dispatchers.IO) {
			_authenticationState.update { it.copy(loading = true) }
			val fcmToken = ChatHelper.getFcmToken()
			_onBoardingUserState.value.user.let { onBoardingUser ->
				authenticationRepository
					.signUpUser(
						deviceId = onBoardingUser.deviceId,
//						deviceId = "Xiomi",
						fcmToken = fcmToken,
						mobileNumber = onBoardingUser.mobileNumber,
						name = onBoardingUser.name,
						language = onBoardingUser.language,
						identity = "FARMER",
						village = onBoardingUser.village,
						district = onBoardingUser.district,
						taluk = onBoardingUser.taluk,
						pincode = onBoardingUser.pincode,
						crops = onBoardingUser.crops,
						coordinates = _onBoardingUserState.value.user.coordinates,
						state = onBoardingUser.state,
						profileImage = null
					)
					.onSuccess { auth ->
						tokenManager.saveAccessTokens(
							accessToken = auth.accessToken!!,
							refreshToken = auth.refreshToken!!
						)
						tokenManager.saveFcmToken(
							fcmToken = fcmToken
						)
						_authenticationState.update {
							it.copy(
								auth = auth,
							)
						}
                        getCoordinates("${auth.farmer.state!!}, ${auth.farmer.district!!}, ${auth.farmer.taluk!!}, ${auth.farmer.taluk!!}, ${auth.farmer.village}")
						createFarm()
						addExtraCrops()
						saveUser()
						mixpanel.identify(auth.farmer.farmerId, true)
						mixpanel.people.set("name", auth.farmer.name)
						mixpanel.people.set("mobileNumber", auth.farmer.mobileNumber)
						mixpanel.people.set("village", auth.farmer.village)
						mixpanel.people.set("language", auth.farmer.language)
						mixpanel.track("RegistrationPage", JSONObject().apply {
							put("success", true)
						})
						auth.farmer.let { farmer ->
							cleverTap.onUserLogin(mapOf(
								"UserType" to "FARMER",
								"UserId" to farmer.farmerId,
								"UserName" to farmer.name,
								"MobileNumber" to farmer.mobileNumber,
								"Village" to farmer.village,
								"Pincode" to farmer.pincode,
								"District" to farmer.district,
								"Taluk" to farmer.taluk,
								"Language" to farmer.language
							))
						}
						cleverTap.pushFcmRegistrationId(fcmToken, true)
						delay(2500)
						_authenticationState.update {
							it.copy(
								loading = false,
								success = true,
							)
						}
					}
					.onError {
						_authenticationState.update {
							it.copy(
								loading = false,
								success = false
							)
						}
						_events.send(ErrorEvent.Error(it))
						mixpanel.track("RegistrationPage", JSONObject().apply {
							put("success", false)
							put("message", it.message)
						})
					}
			}
		}
	}

	private suspend fun getCoordinates(village: String) {
		authenticationRepository
			.getCoordinates(village)
			.onSuccess {coordinate ->
				coordinateManager.saveCoordinates(
					latitude = coordinate.latitude,
					longitude = coordinate.longitude
				)
				_onBoardingUserState.update { onBoardingUserState ->
					onBoardingUserState.copy(
						user = onBoardingUserState.user.copy(
							coordinates = Coordinates(
								latitude = coordinate.latitude,
								longitude = coordinate.longitude
							)
						)
					)
				}
			}
			.onError {
				_events.send(ErrorEvent.Error(it))
				mixpanel.track("RegistrationPage", JSONObject().apply {
					put("success", false)
					put("message", it.message)
				})
			}
	}

	private suspend fun createFarm() {
		val result = cropsRepository.createFarm(
			district = _onBoardingUserState.value.user.district,
			taluk = _onBoardingUserState.value.user.taluk,
			village = _onBoardingUserState.value.user.village,
			coordinates = _onBoardingUserState.value.user.coordinates,
		)

		result.onSuccess { farm ->
			_onBoardingUserState.update { onBoardingUser ->
				onBoardingUser.copy(
					user = onBoardingUser.user.copy(farmId = farm.farmId)
				)
			}
			// ✅ wait until crops are done
			createCrops()
		}.onError {
			mixpanel.track("Page", JSONObject().apply {
				put("name", "Registration")
				put("success", false)
				put("message", it.message)
			})
		}
	}
	
	private suspend fun updateFcmToken(
		farmerId: String,
		fcmToken: String,
	){
		authenticationRepository
			.updateTokens(
				farmerId = farmerId,
				fcmToken = fcmToken,
			)
		cleverTap.pushFcmRegistrationId(fcmToken, true)
	}

	private suspend fun createCrops() = coroutineScope {
		val farmId = _onBoardingUserState.value.user.farmId

		// launch one coroutine per crop
		_onBoardingUserState.value.user.crops.forEach { crop ->
			launch {
				cropsRepository
					.createCrops(
						farmId = farmId,
						cropTypes = getCropType(crop)
					)
					.onSuccess {
						mixpanel.track("CropAdded", JSONObject().apply {
							put("crop", crop)
							put("source", "Registration")
						})
					}
					.onError {
						mixpanel.track("Page", JSONObject().apply {
							put("name", "Registration")
							put("success", false)
							put("message", it.message)
						})
					}
			}
		}
		// ⚡ this scope suspends until ALL launches finish
	}
	
	private suspend fun getFarm(){
		cropsRepository
			.getFarm()
			.onSuccess { farm ->
				_onBoardingUserState.update { onBoardingUser ->
					onBoardingUser.copy(
						user = onBoardingUser.user.copy(
							farmId = farm.farmId
						)
					)
				}
				farm.superCrops.forEach { crop ->
					addCrop(
						superCrop = crop,
						farmId = farm.farmId
					)
				}
			}
	}
	
	private suspend fun addCrop(superCrop: SuperCrop, farmId: String){
		cropsRepository.addCropLocal(
			superCrop = superCrop,
			farmId = farmId
		)
	}
	private suspend fun addExtraCrops(){
		authenticationRepository
			.addExtraCrops(
				extraCrops = _onBoardingUserState.value.user.extraCrops,
				id = _authenticationState.value.auth.farmer.farmerId!!
			).onSuccess {
				_authenticationState.update {
					it.copy(
						loading = false,
						success = true,
					)
				}
				
				_onBoardingUserState.value.user.extraCrops.forEach {crop ->
					mixpanel.track("ExtraCropAdded", JSONObject().apply {
						put("crop", crop)
						put("source", "Registration")
					})
				}
			}
	}
	
	private suspend fun saveUser(){
		authenticationRepository.saveUser(
			farmer = _authenticationState.value.auth
				.farmer.copy(
					farmId = _onBoardingUserState.value.user.farmId,
					extraCrops = _onBoardingUserState.value.user.extraCrops
				)
		)
	}
}