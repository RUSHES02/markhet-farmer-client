package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.Banana
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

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
    val tarWeight: Float? = null,
    val price: Int? = null,
    val quantity: Int? = null,
)

fun Banana.toBananaRequest(): BananaRequest {
    return BananaRequest(
        bananaVariety = variety ?: "Nendra",
        cutCount = cutCount,
        cutType = cutType,
        generalHarvestCycleInDays = if(generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        isReadyToHarvest = isReadyToHarvest,
        isVerified = isVerified,
        nextHarvestDate = nextHarvestDate,
        numberOfTrees = numberOfTrees,
        numberOfTreesRTH = numberOfTreesRTH,
        tarShape = tarShape,
        tarWeight = tarWeight,
        price = price,
        quantity = quantity
    )
}

fun BananaRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        put("bananaVariety", JsonPrimitive(bananaVariety)) // Default value always included
        cutCount?.let { put("cutCount", JsonPrimitive(it)) }
        cutType?.let { put("cutType", JsonPrimitive(it)) }
        generalHarvestCycleInDays?.let { put("generalHarvestCycleInDays", JsonPrimitive(it)) }
        isReadyToHarvest?.let { put("isReadyToHarvest", JsonPrimitive(it)) }
        isVerified?.let { put("isVerified", JsonPrimitive(it)) }
        nextHarvestDate?.let { put("nextHarvestDate", JsonPrimitive(it)) }
        numberOfTrees?.let { put("numberOfTrees", JsonPrimitive(it)) }
        numberOfTreesRTH?.let { put("numberOfTreesRTH", JsonPrimitive(it)) }
        tarShape?.let { put("tarShape", JsonPrimitive(it)) }
        tarWeight?.let { put("tarWeight", JsonPrimitive(it)) }
        price?.let { put("price", JsonPrimitive(it)) }
        quantity?.let { put("quantity", JsonPrimitive(it)) }
        put("bananaVariety", JsonPrimitive(bananaVariety))
    }
}
