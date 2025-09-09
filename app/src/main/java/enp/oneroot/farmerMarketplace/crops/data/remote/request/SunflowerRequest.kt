package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.Sunflower
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
data class SunflowerRequest(
    val sunflowerVariety: String? = null,
    val isReadyToHarvest: Boolean? = null,
    val isVerified: Boolean? = null,
    val nextHarvestDate: String? = null,
    val lastHarvestDate: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val updatedAt: String? = null,
    val price: Int? = null,
    val otherVarietySelected: Boolean? = null,
    val otherVarietyName: String? = null,
    val quantity: Float? = null,
)

fun Sunflower.toSunflowerRequest(): SunflowerRequest {
    return SunflowerRequest(
        sunflowerVariety = variety,
        isReadyToHarvest = isReadyToHarvest,
        isVerified = isVerified,
        nextHarvestDate = nextHarvestDate,
        lastHarvestDate = lastHarvestDate,
        generalHarvestCycleInDays = if (generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        updatedAt = updatedAt,
        price = price,
        otherVarietySelected = otherVarietySelected,
        otherVarietyName = otherVarietyName,
        quantity = quantity
    )
}

fun SunflowerRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        put("sunflowerVariety", JsonPrimitive(sunflowerVariety)) // always included
        isReadyToHarvest?.let { put("isReadyToHarvest", JsonPrimitive(it)) }
        isVerified?.let { put("isVerified", JsonPrimitive(it)) }
        nextHarvestDate?.let { put("nextHarvestDate", JsonPrimitive(it)) }
        lastHarvestDate?.let { put("lastHarvestDate", JsonPrimitive(it)) }
        generalHarvestCycleInDays?.let { put("generalHarvestCycleInDays", JsonPrimitive(it)) }
        updatedAt?.let { put("updatedAt", JsonPrimitive(it)) }
        price?.let { put("price", JsonPrimitive(it)) }
        otherVarietySelected?.let { put("otherVarietySelected", JsonPrimitive(it)) }
        otherVarietyName?.let { put("otherVarietyName", JsonPrimitive(it)) }
        quantity?.let { put("quantity", JsonPrimitive(it)) }
    }
}