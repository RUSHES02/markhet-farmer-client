package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

data class MaizeRequest(
    val maizeVariety: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val lastHarvestDate: String? = null,
    val willYouDryIt: Boolean? = null,
    val acresExpected: Int? = null,
    val isReadyToHarvest: Boolean? = null,
    val nextHarvestDate: String? = null,
    val price: Int? = null,
    val otherVarietySelected: Boolean? = null,
    val otherVarietyName: String? = null,
    val quantity: Float? = null,
    val moisturePercent: Float? = null,
)

fun Maize.toMaizeRequest(): MaizeRequest {
    return MaizeRequest(
        maizeVariety = variety,
        generalHarvestCycleInDays = if (generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        lastHarvestDate = lastHarvestDate,
        willYouDryIt = willYouDryIt,
        acresExpected = acresExpected,
        isReadyToHarvest = isReadyToHarvest,
        nextHarvestDate = nextHarvestDate,
        price = price,
        otherVarietySelected = otherVarietySelected,
        otherVarietyName = otherVarietyName,
        quantity = quantity,
        moisturePercent = moisturePercent,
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
        otherVarietySelected?.let { put("otherVarietySelected", JsonPrimitive(it)) }
        otherVarietyName?.let { put("otherVarietyName", JsonPrimitive(it)) }
        quantity?.let { put("quantity", JsonPrimitive(it)) }
        moisturePercent?.let { put("moisturePercent", JsonPrimitive(it)) }
    }
}