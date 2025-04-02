package enp.oneroot.farmerMarketplace.authentication.presentation.viewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.authentication.domain.AuthenticationRepository
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.PincodeInfo
import enp.oneroot.farmerMarketplace.authentication.presentation.state.AuthenticationState
import enp.oneroot.farmerMarketplace.authentication.presentation.state.OnBoardingUserSate
import enp.oneroot.farmerMarketplace.authentication.presentation.state.OtpState
import enp.oneroot.farmerMarketplace.authentication.presentation.state.SendOtpState
import enp.oneroot.farmerMarketplace.core.data.local.FarmerCoordinateManager
import enp.oneroot.farmerMarketplace.core.data.local.TokenManager
import enp.oneroot.farmerMarketplace.core.domain.util.ErrorEvent
import enp.oneroot.farmerMarketplace.core.domain.util.onError
import enp.oneroot.farmerMarketplace.core.domain.util.onSuccess
import enp.oneroot.farmerMarketplace.core.presentation.utils.ChatHelper
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType
import enp.oneroot.farmerMarketplace.crops.domain.CropsRepository
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject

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
	
	fun onAction(action: OtpAction) {
		when(action) {
			is OtpAction.OnChangeFieldFocused -> {
				_state.update { it.copy(
					focusedIndex = action.index
				) }
			}
			is OtpAction.OnEnterNumber -> {
				enterNumber(action.number, action.index)
			}
			OtpAction.OnKeyboardBack -> {
				val previousIndex = getPreviousFocusedIndex(state.value.focusedIndex)
				_state.update { it.copy(
					code = it.code.mapIndexed { index, number ->
						if(index == previousIndex) {
							null
						} else {
							number
						}
					},
					focusedIndex = previousIndex
				) }
			}
		}
	}
	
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
	
	private val _sendOtpState = MutableStateFlow(SendOtpState())
	val sendOtpState = _sendOtpState.asStateFlow()
	fun sendOtp(
		mobileNumber: String
	){
		viewModelScope.launch(Dispatchers.IO) {
			_sendOtpState.update {  it.copy(loading = true) }
			authenticationRepository
				.sendOtp(
					mobileNumber = mobileNumber
				)
				.onSuccess { result ->
					_sendOtpState.update {
						it.copy(
							loading = false,
							data = result,
							success = true
						)
					}
				}
				.onError {
					_sendOtpState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(it))
				}
		}
	}
	
	private val _pincodeInfoList = MutableStateFlow<List<PincodeInfo>>(emptyList())
	val pincodeInfoList: StateFlow<List<PincodeInfo>> = _pincodeInfoList
	
	fun getPincodeInfoList(pincode: String){
		viewModelScope.launch(Dispatchers.IO) {
			authenticationRepository
				.getPincodeInfo(
					pincode = pincode
				)
				.onSuccess { pincodeInfoList ->
					_pincodeInfoList.value = pincodeInfoList.data
				}
				.onError {
					_authenticationState.update {
						it.copy(
							loading = false,
							success = false
						)
					}
					_events.send(ErrorEvent.Error(it))
				}
		}
	}
	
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
	
	fun saveAuthDetails(
		name: String,
		pincode: String,
		village: String
	){
		val locationDetails: PincodeInfo = _pincodeInfoList.value.findLast {
			it.village == village
		} ?: _pincodeInfoList.value[0]
		
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					name = name,
					pincode = pincode,
					village = village,
					district = locationDetails.district,
					taluk = locationDetails.taluk,
				)
			)
		}
	}
	
	fun saveCropSelection(
		selectedCrops: List<String>,
		selectedExtraCrops: List<String>,
	){
		_onBoardingUserState.update {
			it.copy(
				user = it.user.copy(
					crops = selectedCrops,
					extraCrops = selectedExtraCrops
				)
			)
		}
	}
	
	private val _authenticationState = MutableStateFlow(AuthenticationState())
	val authenticationState = _authenticationState.asStateFlow()
	fun checkUser(
		context: Context,
		otp: String
	) {
		viewModelScope.launch(Dispatchers.IO) {
			_authenticationState.update { it.copy(loading = true) }
			
			val fcmToken = ChatHelper.getFcmToken()
			val deviceId = ChatHelper.getAndroidId(context)
			
			_onBoardingUserState.value.user.let { loginUser ->
				authenticationRepository
					.loginUser(
						mobileNumber = loginUser.mobileNumber,
						otp = otp,
						deviceId = deviceId,
					)
					.onSuccess { auth ->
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
							_authenticationState.update {
								it.copy(
									loading = false,
									success = false,
									auth = auth,
									state = auth.status
								)
							}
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
			getCoordinates("${auth.farmer.village!!}, ${auth.farmer.pincode}")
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
						getCoordinates("${auth.farmer.village!!}, ${auth.farmer.pincode}")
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
						delay(1000)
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
	
	private suspend fun createFarm(){
		cropsRepository
			.createFarm(
				district = _onBoardingUserState.value.user.district,
				taluk = _onBoardingUserState.value.user.taluk,
				village = _onBoardingUserState.value.user.village,
				pincode = _onBoardingUserState.value.user.pincode,
				coordinates = _onBoardingUserState.value.user.coordinates,
			)
			.onSuccess {farm ->
				_onBoardingUserState.update { onBoardingUser ->
					onBoardingUser.copy(
						user = onBoardingUser.user.copy(
							farmId = farm.farmId
						)
					)
				}
				createCrops()
			}
			.onError {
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
	
	private suspend fun createCrops(){
		val farmId = _onBoardingUserState.value.user.farmId
		_onBoardingUserState.value.user.crops.forEach{ crop ->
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