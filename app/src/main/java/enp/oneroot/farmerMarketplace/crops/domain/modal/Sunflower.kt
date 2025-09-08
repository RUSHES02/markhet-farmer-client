package enp.oneroot.farmerMarketplace.crops.domain.modal

import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.crops.domain.CropTransformer
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates
import enp.oneroot.farmerMarketplace.home.domain.modal.CropProfileStatus
import enp.oneroot.farmerMarketplace.home.domain.util.ProgressCheck
import enp.oneroot.farmerMarketplace.home.presentation.modals.CropInfoUi

data class Sunflower(
    override val cropId: String,
    override val isReadyToHarvest: Boolean = false,
    override val nextHarvestDate: String? = null,
    override val variety: String? = null,
    override val distance: Double = 0.0,
    override val score: Int = 0,
    override val isVerified: Boolean = false,
    override val isPremium: Boolean = false,
    override val measure: String? = null,
    override val price: Int? = null,
    override val quantity: Float? = null,
    override val cropReportedType: CropReportedType? = null,
    override val cropCoordinates: Coordinates? = null,
    override val createdAt: String? = null,
    override val images: List<String> = emptyList(),
    override val infoTags: List<String> = emptyList(),
    override val cropType: CropTypes = CropTypes.SUNFLOWER,
    override val otherVarietySelected: Boolean? = null,
    override val otherVarietyName: String? = null,

    val lastHarvestDate: String? = null,
    val generalHarvestCycleInDays: Int? = null,
    val updatedAt: String? = null,
    val isImageVarified: Boolean? = null,
): SuperCrop(), CropTransformer {
    override fun toCropInfoUi(): CropInfoUi {
        return CropInfoUi(
            cropProfileStatus = cropProfileStatus(),
            readyToHarvest = isReadyToHarvest,
            cropType = CropTypes.TURMERIC,
            nextHarvestDate = nextHarvestDate ?: "",
            cropId = cropId,
            daysLeftToHarvest = if (nextHarvestDate.isNullOrEmpty()) 0
            else DateCalculator.daysLeft(nextHarvestDate),
            generalHarvestCycle = generalHarvestCycleInDays?.toLong()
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