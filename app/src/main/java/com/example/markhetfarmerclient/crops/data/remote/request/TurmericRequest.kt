package com.example.markhetfarmerclient.crops.data.remote.request

data class TurmericRequest(
    val bulbQuantity: Double? = null,
    val fingerQuantity: Double? = null,
    val generalHarvestCycleInDays: Int? = null,
    val isDoublePolished: Boolean? = null,
    val isHarvested: Boolean? = null,
    val isIPM: Boolean? = null,
    val isOrganic: Boolean? = null,
    val isPolished: Boolean? = null,
    val isRaw: Boolean? = null,
    val isSinglePolished: Boolean? = null,
    val isUnpolished: Boolean? = null,
    val nextHarvestDate: String? = null,
    val region: String? = null,
    val totalQuantity: Double? = null,
    val turmericVariety: String = "Erode"
)