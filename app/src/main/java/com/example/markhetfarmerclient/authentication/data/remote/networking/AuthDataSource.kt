package com.example.markhetfarmerclient.authentication.data.remote.networking

import com.example.markhetfarmerclient.authentication.data.remote.dto.AuthResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.CreateFarmResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.GetCoordinatesResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.GetFarmsResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.PinCodeResponse
import com.example.markhetfarmerclient.authentication.data.remote.dto.RefreshTokenDto
import com.example.markhetfarmerclient.authentication.data.remote.dto.SendOtpResponse
import com.example.markhetfarmerclient.authentication.data.remote.mapper.toAuth
import com.example.markhetfarmerclient.authentication.data.remote.mapper.toCoordinates
import com.example.markhetfarmerclient.authentication.data.remote.mapper.toFarm
import com.example.markhetfarmerclient.authentication.data.remote.mapper.toPinCodeResponse
import com.example.markhetfarmerclient.authentication.data.remote.mapper.toRefreshToken
import com.example.markhetfarmerclient.authentication.data.remote.mapper.toSendOtp
import com.example.markhetfarmerclient.authentication.data.remote.request.CreateFarmRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.ExtraCropsRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.LoginRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.RefreshTokenRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.SendOtpRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.SignUpRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.UpdateFcmRequest
import com.example.markhetfarmerclient.authentication.domain.modal.Auth
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfoList
import com.example.markhetfarmerclient.authentication.domain.modal.RefreshToken
import com.example.markhetfarmerclient.authentication.domain.modal.SendOtp
import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.home.domain.modal.Coordinates
import com.example.markhetfarmerclient.authentication.domain.modal.Farm
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthDataSource(
	private val httpClient: HttpClient
) {
	val TAG = "AuthDataSource"
	suspend fun sendOtp(request: SendOtpRequest): Result<SendOtp, NetworkError> {
		return safeCall<SendOtpResponse> {
			httpClient.post(
				urlString = constructUrl("/otp/send")
			) {
				setBody(request)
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
			){
				headers{
					append("Accept-Language", "en")
				}
			}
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
			){
				headers{
					append("Accept-Language", "en")
				}
			}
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