package com.example.markhetfarmerclient.profile.data.remote.networking

import com.example.markhetfarmerclient.core.data.networking.constructUrl
import com.example.markhetfarmerclient.core.data.networking.safeCall
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.core.domain.util.map
import com.example.markhetfarmerclient.profile.data.remote.dto.UpdateUserDto
import com.example.markhetfarmerclient.profile.data.remote.mapper.toUpdateUser
import com.example.markhetfarmerclient.profile.data.remote.request.LogoutUserRequest
import com.example.markhetfarmerclient.profile.domain.modal.UpdateUser
import io.ktor.client.HttpClient
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class ProfileDataSource(
	private val httpClient: HttpClient
) {
	val TAG = "ProfileDataSource"
	
	suspend fun updatePhoneNumber(mobileNumber: String, id: String): Result<UpdateUser, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("mobileNumber" to mobileNumber)
				)
			}
		}.map { it.toUpdateUser() }
	}
	
	suspend fun updatePrice(price: Double, id: String): Result<UpdateUser, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("price" to price)
				)
			}
		}.map { it.toUpdateUser() }
	}
	
	suspend fun updateLanguage(language: String, id: String): Result<UpdateUser, NetworkError> {
		return safeCall<UpdateUserDto> {
			httpClient.patch(
				urlString = constructUrl("/users/${id}")
			){
				setBody(
					mapOf("language" to language)
				)
			}
		}.map { it.toUpdateUser() }
	}
	
	suspend fun logoutUser(request: LogoutUserRequest): Result<Unit, NetworkError> {
		return safeCall {
			httpClient.post(
				urlString = constructUrl("/auth/logout")
			){
				setBody(request)
			}
		}
	}
}