package com.example.markhetfarmerclient.authentication.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateFarmResponse(
    val data: FarmDto,
    val message: String,
    val status: Int
)