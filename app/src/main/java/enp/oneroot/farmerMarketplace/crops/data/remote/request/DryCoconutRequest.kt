package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.DryCoconut
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

data class DryCoconutRequest(
    val generalHarvestCycleInDays: Int? = null,
    val isHarvested: Boolean? = null,
    val isOnTree: Boolean? = null,
    val isReadyToHarvest: Boolean? = null,
    val isVerified: Boolean? = null,
    val isWithHusk: Boolean? = null,
    val isWithSemiHusk: Boolean? = null,
    val nextHarvestDate: String? = null,
    val numberOfNutsAvailable: Int? = null,
    val numberOfTrees: Int? = null,
    val price: Int? = null,
    val dryCoconutVariety: String = "Naati",
    val quantity: Int? = null,
)

fun DryCoconut.toDryCoconutRequest(): DryCoconutRequest {
    return DryCoconutRequest(
        generalHarvestCycleInDays = if(generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        isHarvested = isHarvested,
        isOnTree = isOnTree,
        isReadyToHarvest = isReadyToHarvest,
        isVerified = isVerified,
        isWithHusk = isWithHusk,
        isWithSemiHusk = isWithSemiHusk,
        nextHarvestDate = nextHarvestDate,
        numberOfNutsAvailable = numberOfNutsAvailable,
        numberOfTrees = numberOfTrees,
        price = price,
        dryCoconutVariety = variety ?: "Naati",
        quantity = quantity
    )
}

fun DryCoconutRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        generalHarvestCycleInDays?.let { put("generalHarvestCycleInDays", JsonPrimitive(it)) }
        isHarvested?.let { put("isHarvested", JsonPrimitive(it)) }
        isOnTree?.let { put("isOnTree", JsonPrimitive(it)) }
        isReadyToHarvest?.let { put("isReadyToHarvest", JsonPrimitive(it)) }
        isVerified?.let { put("isVerified", JsonPrimitive(it)) }
        isWithHusk?.let { put("isWithHusk", JsonPrimitive(it)) }
        isWithSemiHusk?.let { put("isWithSemiHusk", JsonPrimitive(it)) }
        nextHarvestDate?.let { put("nextHarvestDate", JsonPrimitive(it)) }
        numberOfNutsAvailable?.let { put("numberOfNutsAvailable", JsonPrimitive(it)) }
        numberOfTrees?.let { put("numberOfTrees", JsonPrimitive(it)) }
        price?.let { put("price", JsonPrimitive(it)) }
        quantity?.let { put("quantity", JsonPrimitive(it)) }
        put("dryCoconutVariety", JsonPrimitive(dryCoconutVariety))
    }
}
