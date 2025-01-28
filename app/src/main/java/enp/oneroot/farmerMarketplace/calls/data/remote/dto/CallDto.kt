package enp.oneroot.farmerMarketplace.calls.data.remote.dto

import enp.oneroot.farmerMarketplace.core.data.networking.CropDtoSerializer
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.CropDto
import kotlinx.serialization.Serializable

@Serializable
data class CallDto(
    val from: CallUserDto? = null,
    val to: CallUserDto? = null,
    val crop: @Serializable(with = CropDtoSerializer::class) CropDto,
    val answered: Boolean? = null,
    val callId: String? = null,
    val callToNumber: String? = null,
    val callerIdNumber: String? = null,
    val createdAt: String,
    val duration: String? = null,
    val endStamp: String? = null,
    val id: String? = null,
    val recordingUrl: String? = null,
    val startStamp: String? = null,
    val updatedAt: String,
    val uuid: String? = null
)