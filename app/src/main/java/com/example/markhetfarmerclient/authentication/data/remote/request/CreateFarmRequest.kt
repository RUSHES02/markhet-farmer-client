package com.example.markhetfarmerclient.authentication.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateFarmRequest(
    val coordinates: CoordinatesRequest,
    val district: String,
    val pincode: String,
    val taluk: String,
    val village: String,
)