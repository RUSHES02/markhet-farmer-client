package enp.oneroot.farmerMarketplace.crops.data.remote.dto

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.CoordinatesDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.MetaTagsDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Turmeric")
data class TurmericDto(
    override val id: String,
    override val isVerified: Boolean? = false,
    override val isReadyToHarvest: Boolean? = false,
    override val nextHarvestDate: String? = null,
    override val score: Int? = 0,
    override val meta: List<MetaTagsDto> = emptyList(),
    override val isPremium: Boolean? = false,
    override val measure: String? = null,
    override val price: Int? = null,
    override val quantity: Float? = null,
    override val cropCoordinates: CoordinatesDto? = null,
    override val cropStatus: String? = null,
    override val createdAt: String? = null,
    override val images: List<String>? = emptyList(),
    override val cropName: String,
    override val otherVarietySelected: Boolean? = null,
    override val otherVarietyName: String? = null,

    // ===== Turmeric-specific fields =====
    val region: String? = null,
    val turmericVariety: String? = null,
    val isHarvested: Boolean? = null,
    val isOrganic: Boolean? = null,
    val generalHarvestCycleInDays: Int? = null,
    val isPolished: Boolean? = null,
    val isUnpolished: Boolean? = null,
    val isSinglePolished: Boolean? = null,
    val isDoublePolished: Boolean? = null,
    val isRaw: Boolean? = null,
    val isRegular: Boolean? = null,
    val totalQuantity: Float? = null,
    val fingerQuantity: Float? = null,
    val bulbQuantity: Float? = null,
    val isIPM: Boolean? = null,
    val isImageVarified: Boolean? = false,
    val updatedAt: String? = null,
): CropDto()