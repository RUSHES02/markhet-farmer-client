package com.example.markhetfarmerclient.authentication.data.repository

import android.util.Log
import com.example.markhetfarmerclient.authentication.data.remote.networking.AuthDataSource
import com.example.markhetfarmerclient.authentication.data.remote.request.LoginRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.SendOtpRequest
import com.example.markhetfarmerclient.authentication.data.remote.request.SignUpRequest
import com.example.markhetfarmerclient.authentication.domain.modal.Auth
import com.example.markhetfarmerclient.authentication.domain.AuthenticationRepository
import com.example.markhetfarmerclient.core.domain.modal.Buyer
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfoList
import com.example.markhetfarmerclient.authentication.domain.modal.SendOtp
import com.example.markhetfarmerclient.authentication.domain.modal.StreamToken
import com.example.markhetfarmerclient.core.data.local.dao.FarmerDao
import com.example.markhetfarmerclient.core.data.local.mapper.toBuyerEntity
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetbuyerclient.home.domain.modal.Coordinates

const val TAG = "AuthenticationRepository"

class AuthenticationRepositoryImpl(
	private val authDataSource: AuthDataSource,
	private val buyerDao: FarmerDao
) : AuthenticationRepository {
	
	val TAG = "AuthenticationRepository"
	
	override suspend fun sendOtp(mobileNumber: String): Result<SendOtp, NetworkError> {
		val response = authDataSource.sendOtp(
			SendOtpRequest(
				mobileNumber = mobileNumber
			)
		)
		Log.d(TAG, "SendOtp: $response")
		return response
	}
	
	override suspend fun loginUser(
		mobileNumber: String,
		otp: String,
		deviceId: String
	) : Result<Auth, NetworkError> {
		val response = authDataSource.loginUser(
			LoginRequest(
				mobileNumber = mobileNumber,
				otp = otp,
				deviceId = deviceId
			)
		)
		Log.d(TAG, "Login: $response")
		
		return response
	}
	
	override suspend fun signUpUser(
		deviceId: String,
		district: String,
		fcmToken: String,
		identity: String,
		language: String,
		mobileNumber: String,
		name: String,
		taluk: String,
		village: String,
		pincode: String,
		crops: List<String>
	) : Result<Auth, NetworkError> {
		val response = authDataSource.signUpUser(
			SignUpRequest(
				deviceId = deviceId,
				district = district,
				fcmToken = fcmToken,
				identity = identity,
				language = language,
				mobileNumber = mobileNumber,
				name = name,
				taluk = taluk,
				village = village,
				pincode = pincode,
				cropNames = crops
			)
		)
		Log.d(TAG, "SignUp: $response")
		
		return response
	}
	
	override suspend fun getPincodeInfo(pincode: String): Result<PincodeInfoList, NetworkError> {
		val response = authDataSource.getPincodeInfo(pincode)
		return  response
	}
	
	override suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError> {
		val response = authDataSource.getCoordinates(address = address)
		return  response
	}
	
	override suspend fun getStreamToken(): Result<StreamToken, NetworkError> {
		val response = authDataSource.getSteamToken()
		return response
	}
	
	override suspend fun saveUser(buyer: Buyer) {
		buyerDao.updateFarmer(buyer.toBuyerEntity())
		Log.d(TAG, "saveUser: $buyer")
	}
}