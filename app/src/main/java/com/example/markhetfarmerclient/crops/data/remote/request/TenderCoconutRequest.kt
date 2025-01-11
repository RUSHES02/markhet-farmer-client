package com.example.markhetfarmerclient.crops.data.remote.request

import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut

data class TenderCoconutRequest(
    val ageOfTree: Int? = null,
    val chutePercentage: Int? = null,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Int? = null,
    val isOrganic: Boolean? = null,
    val isReadyToHarvest: Boolean? = null,
    val lastHarvestDate: String? = null,
    val nextHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
    val tenderCoconutVariety: String = "Naati"
)

fun TenderCoconut.toTenderCoconutRequest(): TenderCoconutRequest {
    return TenderCoconutRequest(
        ageOfTree = ageOfTree,
        chutePercentage = chutePercentage,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        heightOfTree = heightOfTree,
        isOrganic = false,
        isReadyToHarvest = isReadyToHarvest,
        lastHarvestDate = lastHarvestDate,
        nextHarvestDate = nextHarvestDate,
        numberOfNuts = numberOfNuts,
        numberOfTrees = numberOfTrees,
        nutsFromLastHarvest = nutsFromLastHarvest,
        tenderCoconutVariety = variety ?: "Naati"
    )
}
