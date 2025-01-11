package com.example.markhetfarmerclient.crops.data.remote.request

import com.example.markhetfarmerclient.crops.domain.modal.Turmeric
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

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
    val turmericVariety: String = "Erode",
    val price: Float? = null,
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
        turmericVariety = variety ?: "Erode",
        price = price,
    )
}

fun TurmericRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        bulbQuantity?.let { put("bulbQuantity", JsonPrimitive(it)) }
        fingerQuantity?.let { put("fingerQuantity", JsonPrimitive(it)) }
        generalHarvestCycleInDays?.let { put("generalHarvestCycleInDays", JsonPrimitive(it)) }
        isDoublePolished?.let { put("isDoublePolished", JsonPrimitive(it)) }
        isHarvested?.let { put("isHarvested", JsonPrimitive(it)) }
        isIPM?.let { put("isIPM", JsonPrimitive(it)) }
        isOrganic?.let { put("isOrganic", JsonPrimitive(it)) }
        isPolished?.let { put("isPolished", JsonPrimitive(it)) }
        isRaw?.let { put("isRaw", JsonPrimitive(it)) }
        isSinglePolished?.let { put("isSinglePolished", JsonPrimitive(it)) }
        isUnpolished?.let { put("isUnpolished", JsonPrimitive(it)) }
        nextHarvestDate?.let { put("nextHarvestDate", JsonPrimitive(it)) }
        region?.let { put("region", JsonPrimitive(it)) }
        totalQuantity?.let { put("totalQuantity", JsonPrimitive(it)) }
        put("turmericVariety", JsonPrimitive(turmericVariety)) // Default value included
        price?.let { put("price", JsonPrimitive(it)) }
    }
}


