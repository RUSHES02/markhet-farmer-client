package enp.oneroot.farmerMarketplace.authentication.data.remote.networking

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.AuthenticateDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.GetCoordinatesDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.LocationListDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.PincodeDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.Details
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.SendOtpDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toAuth
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toCoordinates
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toMultipartFormData
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toRefreshToken
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toSendOtp
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.LoginRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.MetaDataRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SendOtpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateFcmRequest
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.RefreshToken
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.profile.data.remote.dto.UpdateUserDto
import enp.oneroot.farmerMarketplace.profile.data.remote.mapper.toUpdateUser
import io.ktor.client.HttpClient
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

/**
 * AuthDataSource
 *
 * This class is responsible for handling all network requests related to authentication,
 * user management, and location services. It uses an HttpClient to communicate with
 * the remote server and provides methods for sending OTPs, logging in users,
 * signing up users, refreshing tokens, retrieving pincode information,
 * getting coordinates for an address, and updating the FCM token.
 *
 * @property httpClient The Ktor HttpClient instance used for making network requests.
 */
class AuthDataSource(
	private val httpClient: HttpClient
) {
	suspend fun sendOtp(request: SendOtpRequest): Result<SendOtp, NetworkError> {
		return safeCall<SendOtpDto> {
			httpClient.post(
				urlString = constructUrl("/otp/send")
			) {
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toSendOtp() }
	}
	
	suspend fun loginUser(request: LoginRequest): Result<Auth, NetworkError> {
		return safeCall<AuthenticateDto> {
			httpClient.post(
				urlString = constructUrl("/auth/login")
			){
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toAuth() }
	}

//	suspend fun signUpUser(request: SignUpRequest): Result<Auth, NetworkError> {
//		return safeCall<AuthenticateDto> {
//			httpClient.post(
//				urlString = constructUrl("/auth/signup")
//			){
//				setBody(request)
//				contentType(ContentType.Application.Json)
//			}
//		}.map { it.toAuth() }
//	}

	suspend fun signUpUser(request: SignUpRequest): Result<Auth, NetworkError> {
		return safeCall<AuthenticateDto> {
			httpClient.submitFormWithBinaryData(
				url = constructUrl("/auth/signup"),
				formData = request.toMultipartFormData(),
            )
		}.map { it.toAuth() }
	}
	
	suspend fun refreshToken(request: RefreshTokenRequest): Result<RefreshToken, NetworkError> {
		return safeCall<RefreshTokenDto> {
			httpClient.post(
				urlString = constructUrl("/auth/refresh")
			){
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toRefreshToken() }
	}
	
	suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError>{
		return safeCall<GetCoordinatesDto> {
			httpClient.get(
				urlString = constructUrl("/locations/coordinates")
			){
				parameter("address", address)
			}
		}.map { it.toCoordinates() }
	}
	
	suspend fun updateFcmToken(id: String, request: UpdateFcmRequest): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.patch(
				urlString = constructUrl("/users/$id/fcm-token")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun updateCoordinates(request: MetaDataRequest, id: String): Result<Unit, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(request)
			}
		}.map { it.toUpdateUser() }
	}

	suspend fun getStates(): Result<List<String>, NetworkError>{
		return safeCall<LocationListDto> {
			httpClient.get(
				urlString = constructUrl("/newlocations/states")
			)
		}.map { it.data }
	}

	suspend fun getDistricts(state: String): Result<List<String>, NetworkError>{
		return safeCall<LocationListDto> {
			httpClient.get(
				urlString = constructUrl("/newlocations/districts")
			){
				parameter("state", state)
			}
		}.map { it.data }
	}

	suspend fun getTaluk(state: String, district: String): Result<List<String>, NetworkError>{
		return safeCall<LocationListDto> {
			httpClient.get(
				urlString = constructUrl("/newlocations/taluks")
			){
				parameter("state", state)
				parameter("district", district)
			}
		}.map { it.data }
	}

	suspend fun getVillages(state: String, district: String, taluk: String): Result<List<String>, NetworkError>{
		return safeCall<LocationListDto> {
			httpClient.get(
				urlString = constructUrl("/newlocations/villages")
			){
				parameter("state", state)
				parameter("district", district)
				parameter("taluk", taluk)
			}
		}.map { it.data }
	}

	suspend fun getPincode(state: String, district: String, taluk: String, village: String): Result<String, NetworkError>{
		return safeCall<PincodeDto> {
			httpClient.get(
				urlString = constructUrl("/locations/pincode/by-location")
			){
				parameter("state", state)
				parameter("district", district)
				parameter("taluk", taluk)
				parameter("village", village)
			}
		}.map { it.data }
	}
}