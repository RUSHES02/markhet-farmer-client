package enp.oneroot.farmerMarketplace.authentication.presentation.state

import enp.oneroot.farmerMarketplace.authentication.domain.modal.SendOtp

data class SendOtpState(
	val loading: Boolean = false,
	val data: SendOtp = SendOtp(),
	val success: Boolean = false
)

