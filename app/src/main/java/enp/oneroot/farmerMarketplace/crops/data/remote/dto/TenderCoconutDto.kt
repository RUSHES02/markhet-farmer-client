package enp.oneroot.farmerMarketplace.crops.data.remote.dto

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.CoordinatesDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.MetaTagsDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Tender Coconut")
data class TenderCoconutDto(
    override val id: String?,
    override val isReadyToHarvest: Boolean? = false,
    override val score: Int? = 0,
    override val isVerified: Boolean? = false,
    override val meta: List<MetaTagsDto> = emptyList(),
    override val isPremium: Boolean? = false,
    override val measure: String? = null,
    override val price: Int? = null,
    override val quantity: Int? = null,
    override val cropCoordinates: CoordinatesDto?,
    override val cropReportedType: String?,
    override val createdAt: String?,
    override val images: List<String>? = emptyList(),
    val ageOfTree: Int? = null,
    val chutePercentage: Int? = null,
    val generalHarvestCycleInDays: Int? = null,
    val heightOfTree: Int? = null,
    val isOrganic: Boolean? = null,
    val lastHarvestDate: String? = null,
    val nextHarvestDate: String? = null,
    val numberOfNuts: Int? = null,
    val numberOfTrees: Int? = null,
    val nutsFromLastHarvest: Int? = null,
    val hasSpots: Boolean? = null,
    val tenderCoconutVariety: String? = null,
    val updatedAt: String? = null,
): CropDto()