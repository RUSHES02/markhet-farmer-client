package com.example.markhetfarmerclient.crops.data.remote.request

import com.example.markhetfarmerclient.crops.domain.modal.Turmeric

data class TurmericRequest(
    val bulbQuantity: Double? = null,
    val fingerQuantity: Double? = null,
    val generalHarvestCycleInDays: Int? = null,
    val isDoublePolished: Boolean? = null,
    val isHarvested: Boolean? = null,
    val isIPM: Boolean? = null,
    val isOrganic: Boolean? = null,
    val isPolished: Boolean? = null,
    val isRaw: Boolean? = null,
    val isSinglePolished: Boolean? = null,
    val isUnpolished: Boolean? = null,
    val nextHarvestDate: String? = null,
    val region: String? = null,
    val totalQuantity: Double? = null,
    val turmericVariety: String = "Erode"
)
fun Turmeric.toTurmericRequest(): TurmericRequest {
    return TurmericRequest(
        bulbQuantity = bulbQuantity,
        fingerQuantity = fingerQuantity,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        isDoublePolished = polishType == "Double Polished",
        isSinglePolished = polishType == "Single Polished",
        isUnpolished = polishType == "Unpolished",
        isRaw = polishType == "Raw",
        isHarvested = isReadyToHarvest,
        isIPM = turmericType == "IPM",
        isOrganic = turmericType == "Organic",
        isPolished = polishType == "Single Polished" || polishType == "Double Polished",
        nextHarvestDate = nextHarvestDate,
        region = region,
        totalQuantity = totalQuantity,
        turmericVariety = variety ?: "Erode"
    )
}

