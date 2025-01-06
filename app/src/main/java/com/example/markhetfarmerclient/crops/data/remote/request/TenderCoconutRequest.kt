package com.example.markhetfarmerclient.crops.data.remote.request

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