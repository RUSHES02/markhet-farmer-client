package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

data class MaizeRequest(
    val maizeVariety: String = "Yellow Maize",
    val generalHarvestCycleInDays: Int? = null,
    val lastHarvestDate: String? = null,
    val willYouDryIt: Boolean? = null,
    val acresExpected: Int? = null,
    val isReadyToHarvest: Boolean? = null,
    val nextHarvestDate: String? = null,
    val price: Int? = null,
    val updatedAt: String? = null,
    val otherVarietySelected: Boolean? = null,
    val otherVarietyName: String? = null,
)

fun Maize.toMaizeRequest(): MaizeRequest {
    return MaizeRequest(
        maizeVariety = variety ?: "Yellow Maize",
        generalHarvestCycleInDays = if (generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        lastHarvestDate = lastHarvestDate,
        willYouDryIt = willYouDryIt,
        acresExpected = acresExpected,
        isReadyToHarvest = isReadyToHarvest,
        nextHarvestDate = nextHarvestDate,
        price = price,
        updatedAt = updatedAt,
        otherVarietySelected = otherVarietySelected,
        otherVarietyName = otherVarietyName,
    )
}

fun MaizeRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        put("maizeVariety", JsonPrimitive(maizeVariety)) // always include default
        generalHarvestCycleInDays?.let { put("generalHarvestCycleInDays", JsonPrimitive(it)) }
        lastHarvestDate?.let { put("lastHarvestDate", JsonPrimitive(it)) }
        willYouDryIt?.let { put("willYouDryIt", JsonPrimitive(it)) }
        acresExpected?.let { put("acresExpected", JsonPrimitive(it)) }
        isReadyToHarvest?.let { put("isReadyToHarvest", JsonPrimitive(it)) }
        nextHarvestDate?.let { put("nextHarvestDate", JsonPrimitive(it)) }
        price?.let { put("price", JsonPrimitive(it)) }
        updatedAt?.let { put("updatedAt", JsonPrimitive(it)) }
        otherVarietySelected?.let { put("otherVarietySelected", JsonPrimitive(it)) }
        otherVarietyName?.let { put("otherVarietyName", JsonPrimitive(it)) }
    }
}