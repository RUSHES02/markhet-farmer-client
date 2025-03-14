package enp.oneroot.farmerMarketplace.calls.data.remote.dto

import enp.oneroot.farmerMarketplace.core.data.networking.CropDtoSerializer
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.CropDto
import kotlinx.serialization.Serializable

@Serializable
data class CallDto(
    val from: CallUserDto? = null,
    val to: CallUserDto? = null,
    val crop: @Serializable(with = CropDtoSerializer::class) CropDto? = null,
    val answered: Boolean? = null,
//    val callUUID: String? = null,
    val callerIdNumber: String? = null,
    val createdAt: String,
    val endStamp: String? = null,
    val id: String? = null,
    val duration: Int? = null,
    val updatedAt: String,
    val uuid: String? = null
)