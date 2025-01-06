package com.example.markhetfarmerclient.crops.data.remote.request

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