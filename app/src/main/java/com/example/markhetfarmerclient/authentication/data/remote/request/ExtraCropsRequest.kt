package com.example.markhetfarmerclient.authentication.data.remote.request

data class ExtraCropsRequest(
    val key: String = "moreCrops",
    val value: List<String>
)