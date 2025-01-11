package com.example.markhetfarmerclient.crops.data.remote.request

import com.example.markhetfarmerclient.crops.domain.modal.Banana

data class BananaRequest(
    val bananaVariety: String = "Nendra",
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

fun Banana.toBananaRequest(): BananaRequest {
    return BananaRequest(
        bananaVariety = variety ?: "Nendra",
        cutCount = cutCount,
        cutType = cutType,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        isReadyToHarvest = isReadyToHarvest,
        isVerified = isVerified,
        nextHarvestDate = nextHarvestDate,
        numberOfTrees = numberOfTrees,
        numberOfTreesRTH = numberOfTreesRTH,
        tarShape = tarShape,
        tarWeight = tarWeight
    )
}