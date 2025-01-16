package com.example.markhetfarmerclient.authentication.domain

import com.example.markhetfarmerclient.authentication.domain.modal.Auth
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfoList
import com.example.markhetfarmerclient.authentication.domain.modal.SendOtp
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result
import com.example.markhetfarmerclient.home.domain.modal.Coordinates
import com.example.markhetfarmerclient.authentication.domain.modal.Farm

interface AuthenticationRepository {
	
	suspend fun sendOtp(
		mobileNumber: String
	): Result<SendOtp, NetworkError>
	
	suspend fun loginUser(
		mobileNumber: String, 
		otp: String,
		deviceId: String
	): Result<Auth, NetworkError>
	
	suspend fun signUpUser(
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
		crops: List<String>,
	): Result<Auth, NetworkError>
	
	suspend fun getPincodeInfo(
		pincode: String
	): Result<PincodeInfoList, NetworkError>
	
	suspend fun getCoordinates(address: String): Result<Coordinates, NetworkError>
	
	suspend fun updateFcmToken(farmerId: String, fcmToken: String): Result<Unit, NetworkError>
	
	suspend fun createFarm(
		district: String,
		taluk: String,
		village: String,
		pincode: String,
		coordinates: Coordinates,
	): Result<Farm, NetworkError>
	
	suspend fun getFarm(): Result<Farm, NetworkError>
	
	suspend fun addExtraCrops(extraCrops: List<String>, id: String): Result<Unit, NetworkError>
	
	suspend fun saveUser(farmer: Farmer)
}