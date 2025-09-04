package enp.oneroot.farmerMarketplace.crops.data.remote.request

import enp.oneroot.farmerMarketplace.crops.domain.modal.TenderCoconut
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject

data class TenderCoconutRequest(
    val ageOfTree: Float? = null,
    val chutePercentage: Float? = null,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Float? = null,
    val isOrganic: Boolean? = null,
    val isReadyToHarvest: Boolean? = null,
    val lastHarvestDate: String? = null,
    val nextHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
    val tenderCoconutVariety: String = "Naati",
    val price: Int? = null,
    val hasSpots: Boolean? = null,
    val quantity: Int? = null,
)

fun TenderCoconut.toTenderCoconutRequest(): TenderCoconutRequest {
    return TenderCoconutRequest(
        ageOfTree = ageOfTree,
        chutePercentage = chutePercentage,
        generalHarvestCycleInDays = if(generalHarvestCycleInDays == 0) null else generalHarvestCycleInDays,
        heightOfTree = heightOfTree,
        isReadyToHarvest = isReadyToHarvest,
        lastHarvestDate = lastHarvestDate,
        nextHarvestDate = nextHarvestDate,
        numberOfNuts = numberOfNuts,
        numberOfTrees = numberOfTrees,
        nutsFromLastHarvest = nutsFromLastHarvest,
        tenderCoconutVariety = variety ?: "Naati",
        price = price,
        hasSpots = hasSpots,
        quantity = quantity
    )
}

fun TenderCoconutRequest.toJsonObject(): JsonObject {
    return buildJsonObject {
        ageOfTree?.let { put("ageOfTree", JsonPrimitive(it)) }
        chutePercentage?.let { put("chutePercentage", JsonPrimitive(it)) }
        generalHarvestCycleInDays?.let { put("generalHarvestCycleInDays", JsonPrimitive(it)) }
        heightOfTree?.let { put("heightOfTree", JsonPrimitive(it)) }
        isOrganic?.let { put("isOrganic", JsonPrimitive(it)) }
        isReadyToHarvest?.let { put("isReadyToHarvest", JsonPrimitive(it)) }
        lastHarvestDate?.let { put("lastHarvestDate", JsonPrimitive(it)) }
        nextHarvestDate?.let { put("nextHarvestDate", JsonPrimitive(it)) }
        numberOfNuts?.let { put("numberOfNuts", JsonPrimitive(it)) }
        numberOfTrees?.let { put("numberOfTrees", JsonPrimitive(it)) }
        nutsFromLastHarvest?.let { put("nutsFromLastHarvest", JsonPrimitive(it)) }
        put("tenderCoconutVariety", JsonPrimitive(tenderCoconutVariety))
        price?.let { put("price", JsonPrimitive(it)) }
        hasSpots?.let { put("hasSpots", JsonPrimitive(it)) }
        quantity?.let { put("quantity", JsonPrimitive(it)) }
    }
}
