package enp.oneroot.farmerMarketplace.crops.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.crops.domain.CropTransformer
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.home.domain.modal.CropProfileStatus
import enp.oneroot.farmerMarketplace.home.domain.util.ProgressCheck
import enp.oneroot.farmerMarketplace.home.presentation.modals.CropInfoUi

data class Maize (
    override val cropId: String,
    override val variety: String?,
    override val isReadyToHarvest: Boolean,
    override val nextHarvestDate: String? = null,
    override val score: Int,
    override val distance: Double = 0.0,
    override val isVerified: Boolean,
    override val isPremium: Boolean?,
    override val measure: String?,
    override val price: Int?,
    override val quantity: Int?,
    override val cropReportedType: CropReportedType? = null,
    override val cropCoordinates: Coordinates?,
    override val createdAt: String?,
    override val images: List<String>,
    override val infoTags: List<String> = emptyList(),
    override val cropType: CropTypes,

    val generalHarvestCycleInDays: Int? = null,
    val lastHarvestDate: String? = null,
    val isImageVarified: Boolean? = false,
    val willYouDryIt: Boolean? = false,
    val acresExpected: Int? = null,
    val updatedAt: String? = null,
): SuperCrop(), CropTransformer{
    override fun toCropInfoUi(): CropInfoUi {
        return CropInfoUi(
            cropProfileStatus = cropProfileStatus(),
            readyToHarvest = isReadyToHarvest,
            cropType = CropTypes.BANANA,
            nextHarvestDate = nextHarvestDate ?: "",
            cropId = cropId,
            daysLeftToHarvest = if (nextHarvestDate.isNullOrEmpty()) 0
            else DateCalculator.daysLeft(nextHarvestDate),
            generalHarvestCycle = generalHarvestCycleInDays?.toLong(),
        )
    }

    fun cropProfileStatus(): CropProfileStatus {
        return if (!isReadyToHarvest){
            CropProfileStatus.RTH
        }else if (ProgressCheck.calculateProgress(this) < 1f){
            CropProfileStatus.FILL_FORM
        }else {
            CropProfileStatus.GET_BUYERS
        }
    }
}