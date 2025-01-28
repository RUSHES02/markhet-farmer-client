package enp.oneroot.farmerMarketplace.profile.data.remote.mapper

import enp.oneroot.farmerMarketplace.profile.data.remote.dto.UpdateUserDto
import enp.oneroot.farmerMarketplace.profile.domain.modal.UpdateUser

fun UpdateUserDto.toUpdateUser(): UpdateUser{
	return UpdateUser(
		message = message,
		status = status
	)
}
