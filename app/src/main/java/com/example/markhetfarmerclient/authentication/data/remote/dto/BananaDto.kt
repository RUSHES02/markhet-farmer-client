package com.example.markhetfarmerclient.authentication.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Banana")
data class BananaDto(
    override val id: String,
    override val isReadyToHarvest: Boolean,
    val bananaVariety: String,
    val cutCount: Int,
    val cutType: String,
    val generalHarvestCycleInDays: Int,
    val isVerified: Boolean,
    val numberOfTrees: Int,
    val numberOfTreesRTH: Int,
    val readyToHarvestDate: String,
    val tarShape: String,
    val tarWeight: Double
): CropDto()