package com.example.markhetfarmerclient.bookings.data.remote.request

import kotlinx.serialization.Serializable

@Serializable
data class UpdateReservationRequest(
    val status: String
)