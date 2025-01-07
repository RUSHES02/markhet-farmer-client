package com.example.markhetfarmerclient.home.domain.modal

data class Buyer(
	val district: String? = null,
	val buyerId: String,
	val isVerified: Boolean = false,
	val language: String? = null,
	val mobileNumber: String? = null,
	val name: String? = null,
	val pincode: String? = null,
	val taluk: String? = null,
	val village: String? = null
)
