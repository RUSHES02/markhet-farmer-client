package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.Turmeric
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

data class TurmericRequest(
    val isReadyToHarvest: Boolean? = null,
    val bulbQuantity: Float? = null,
    val fingerQuantity: Float? = null,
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
    val totalQuantity: Float? = null,
    val turmericVariety: String = "Erode",
    val price: Int? = null,
    val quantity: Int? = null,
)

fun Turmeric.toTurmericRequest(): TurmericRequest {
    return TurmericRequest(
        isReadyToHarvest = isReadyToHarvest,
        bulbQuantity = bulbQuantity,
        fingerQuantity = fingerQuantity,
        generalHarvestCycleInDays = if(generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        isDoublePolished = if (polishType == "Double Polished") true else null,
        isSinglePolished = if (polishType == "Single Polished") true else null,
        isUnpolished = if (polishType == "Unpolished") true else null,
        isRaw = if (polishType == "Raw") true else null,
        isPolished = if (polishType == "Single Polished" || polishType == "Double Polished") true else null,
        isHarvested = isReadyToHarvest,
        isIPM = if (turmericType == "IPM") true else null,
        isOrganic = if (turmericType == "Organic") true else null,
        nextHarvestDate = nextHarvestDate,
        region = region,
        totalQuantity = totalQuantity,
        turmericVariety = variety ?: "Erode",
        price = price,
        quantity = quantity
    )
}

fun TurmericRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        isReadyToHarvest?.let { put("isReadyToHarvest", JsonPrimitive(it)) }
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
        quantity?.let { put("quantity", JsonPrimitive(it)) }
    }
}


