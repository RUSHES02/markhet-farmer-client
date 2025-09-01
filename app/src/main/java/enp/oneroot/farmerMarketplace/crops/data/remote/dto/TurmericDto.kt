package enp.oneroot.farmerMarketplace.crops.data.remote.dto

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.CoordinatesDto
import enp.oneroot.farmerMarketplace.home.data.remote.dto.MetaTagsDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("Turmeric")
data class TurmericDto(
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
    val bulbQuantity: Double? = null,
    val fingerQuantity: Double? = null,
    val generalHarvestCycleInDays: Int? = null,
    val isDoublePolished: Boolean? = null,
    val isIPM: Boolean? = null,
    val isOrganic: Boolean? = null,
    val isPolished: Boolean? = null,
    val isRaw: Boolean? = null,
    val isRegular: Boolean? = null,
    val isSinglePolished: Boolean? = null,
    val isUnpolished: Boolean? = null,
    val isHarvested: Boolean? = false,
    val nextHarvestDate: String? = null,
    val region: String? = null,
    val totalQuantity: Double? = null,
    val turmericVariety: String? = null,
    val updatedAt: String? = null,
): CropDto()