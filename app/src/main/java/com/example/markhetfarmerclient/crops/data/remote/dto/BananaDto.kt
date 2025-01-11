package com.example.markhetfarmerclient.crops.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Banana")
data class BananaDto(
    override val id: String?,
    override val isReadyToHarvest: Boolean? = false,
    val bananaVariety: String? = null,
    val cutCount: Int? = null,
    val images: List<String>? = emptyList<String>(),
    val cutType: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val isVerified: Boolean? = null,
    val numberOfTrees: Int? = null,
    val numberOfTreesRTH: Int? = null,
    val nextHarvestDate: String? = null,
    val tarShape: String? = null,
    val tarWeight: Double? = null,
    val price: Float? = null,
): CropDto()