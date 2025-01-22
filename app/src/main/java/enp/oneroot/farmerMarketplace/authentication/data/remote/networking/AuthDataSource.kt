package enp.oneroot.farmerMarketplace.authentication.data.remote.networking

import android.util.Log
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.AuthResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.CreateFarmResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.GetCoordinatesResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.GetFarmsResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.PinCodeResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.RefreshTokenDto
import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.SendOtpResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toAuth
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toCoordinates
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toFarm
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toPinCodeResponse
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toRefreshToken
import enp.oneroot.farmerMarketplace.authentication.data.remote.mapper.toSendOtp
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.CreateFarmRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.ExtraCropsRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.LoginRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.RefreshTokenRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SendOtpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.SignUpRequest
import enp.oneroot.farmerMarketplace.authentication.data.remote.request.UpdateFcmRequest
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Auth
import enp.oneroot.farmerMarketplace.authentication.domain.modal.PincodeInfoList
import enp.oneroot.farmerMarketplace.authentication.domain.modal.RefreshToken
import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp
import enp.oneroot.farmerMarketplace.core.data.networking.constructUrl
import enp.oneroot.farmerMarketplace.core.data.networking.safeCall
import enp.oneroot.farmerMarketplace.core.domain.util.NetworkError
import enp.oneroot.farmerMarketplace.core.domain.util.Result
import enp.oneroot.farmerMarketplace.core.domain.util.map
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.authentication.domain.modal.Farm
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json
import java.net.URLEncoder

class AuthDataSource(
	private val httpClient: HttpClient
) {
	val TAG = "AuthDataSource"
	suspend fun sendOtp(request: SendOtpRequest): Result<SendOtp, NetworkError> {
		val encodedTemplate = URLEncoder.encode("MarkhetFarmer", "UTF-8")
		return safeCall<SendOtpResponse> {
			httpClient.post(
				urlString = constructUrl("/otp/send")
			) {
				setBody(
					mapOf(
						"mobileNumber" to request.mobileNumber,
						"template" to encodedTemplate
					)
				)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toSendOtp() }
	}
	
	suspend fun loginUser(request: LoginRequest): Result<Auth, NetworkError> {
		return safeCall<AuthResponse> {
			httpClient.post(
				urlString = constructUrl("/auth/login")
			){
				setBody(request)
				contentType(ContentType.Application.Json)
			}
		}.map { it.toAuth() }
	}
	
	suspend fun getPincodeInfo(pincode: String): Result<PincodeInfoList, NetworkError> {
		return safeCall<PinCodeResponse> {
			httpClient.get(
				urlString = constructUrl("/locations/$pincode")
			)
		}.map { it.toPinCodeResponse() }
	}
	
	suspend fun signUpUser(request: SignUpRequest): Result<Auth, NetworkError> {
		return safeCall<AuthResponse> {
			httpClient.post(
				urlString = constructUrl("/auth/signup")
			){
				setBody(request)
				contentType(ContentType.Application.Json)
			}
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
		return safeCall<GetCoordinatesResponse> {
			httpClient.get(
				urlString = constructUrl("/locations/coordinates")
			){
				parameter("address", address)
			}
		}.map { it.toCoordinates() }
	}

	suspend fun createFarms(request: CreateFarmRequest): Result<Farm, NetworkError> {
		return safeCall<CreateFarmResponse> {
			httpClient.post(
				urlString = constructUrl("/farms")
			){
				setBody(request)
			}
		}.map { it.data.toFarm() }
	}
	
	suspend fun getFarms(): Result<Farm, NetworkError> {
		return safeCall<GetFarmsResponse> {
			httpClient.get(
				urlString = constructUrl("/farms")
			)
		}.map { it.data[0].toFarm() }
	}
	
	suspend fun addExtraCrops(request: Map<String, List<ExtraCropsRequest>>, id: String): Result<Unit, NetworkError>{
		return safeCall {
			httpClient.post(
				urlString = constructUrl("/users/${id}")
			){
				setBody(request)
			}
		}
	}
	
	suspend fun updateFcmToken(id: String, request: UpdateFcmRequest): Result<Unit, NetworkError>{
		return safeCall {
			httpClient.patch(
				urlString = constructUrl("/users/$id/fcm-token")
			){
				setBody(request)
			}
		}
	}
}