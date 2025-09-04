package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

data class MaizeRequest(
    val mazeVariety: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val lastHarvestDate: String? = null,
    val isImageVarified: Boolean? = null,
    val willYouDryIt: Boolean? = null,
    val acresExpected: Int? = null,
    val isReadyToHarvest: Boolean? = null,
    val isVerified: Boolean? = null,
    val nextHarvestDate: String? = null,
    val price: Int? = null,
    val updatedAt: String? = null,
)

fun Maize.toMaizeRequest(): MaizeRequest {
    return MaizeRequest(
        mazeVariety = variety,
        generalHarvestCycleInDays = if (generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        lastHarvestDate = lastHarvestDate,
        isImageVarified = isImageVarified,
        willYouDryIt = willYouDryIt,
        acresExpected = acresExpected,
        isReadyToHarvest = isReadyToHarvest,
        isVerified = isVerified,
        nextHarvestDate = nextHarvestDate,
        price = price,
        updatedAt = updatedAt,
    )
}

fun MaizeRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        put("mazeVariety", JsonPrimitive(mazeVariety)) // always include default
        generalHarvestCycleInDays?.let { put("generalHarvestCycleInDays", JsonPrimitive(it)) }
        lastHarvestDate?.let { put("lastHarvestDate", JsonPrimitive(it)) }
        isImageVarified?.let { put("isImageVarified", JsonPrimitive(it)) }
        willYouDryIt?.let { put("willYouDryIt", JsonPrimitive(it)) }
        acresExpected?.let { put("acresExpected", JsonPrimitive(it)) }
        isReadyToHarvest?.let { put("isReadyToHarvest", JsonPrimitive(it)) }
        isVerified?.let { put("isVerified", JsonPrimitive(it)) }
        nextHarvestDate?.let { put("nextHarvestDate", JsonPrimitive(it)) }
        price?.let { put("price", JsonPrimitive(it)) }
        updatedAt?.let { put("updatedAt", JsonPrimitive(it)) }
    }
}