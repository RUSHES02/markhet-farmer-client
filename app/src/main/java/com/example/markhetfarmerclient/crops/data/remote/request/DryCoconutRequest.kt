package com.example.markhetfarmerclient.crops.data.remote.request

import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut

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
    val numberOfTrees: Int? = null
)

fun DryCoconut.toDryCoconutRequest(): DryCoconutRequest {
    return DryCoconutRequest(
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        isHarvested = isHarvested,
        isOnTree = isOnTree,
        isReadyToHarvest = isReadyToHarvest,
        isVerified = isVerified,
        isWithHusk = isWithHusk,
        isWithSemiHusk = isWithSemiHusk,
        nextHarvestDate = nextHarvestDate,
        numberOfNutsAvailable = numberOfNutsAvailable,
        numberOfTrees = numberOfTrees
    )
}