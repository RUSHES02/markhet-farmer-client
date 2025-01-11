package com.example.markhetfarmerclient.crops.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Dry Coconut")
data class DryCoconutDto(
    override val id: String?,
    override val isReadyToHarvest: Boolean? = false,
    val createdAt: String? = null,
    val dryCoconutVariety: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val images: List<String>? = emptyList<String>(),
    val isHarvested: Boolean = false,
    val isOnTree: Boolean? = null,
    val isVerified: Boolean? = null,
    val isWithHusk: Boolean? = null,
    val isWithSemiHusk: Boolean? = null,
    val numberOfNutsAvailable: Int? = null,
    val nextHarvestDate: String? = null,
    val updatedAt: String? = null,
    val numberOfTrees: Int? = null,
    val price: Float? = null,
): CropDto()