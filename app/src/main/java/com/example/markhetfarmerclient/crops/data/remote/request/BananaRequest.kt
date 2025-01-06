package com.example.markhetfarmerclient.crops.data.remote.request

data class BananaRequest(
    val bananaVariety: String = "Yelakki",
    val cutCount: Int? = null,
    val cutType: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val isReadyToHarvest: Boolean? = null,
    val isVerified: Boolean? = null,
    val nextHarvestDate: String? = null,
    val numberOfTrees: Int? = null,
    val numberOfTreesRTH: Int? = null,
    val tarShape: String? = null,
    val tarWeight: Double? = null
)