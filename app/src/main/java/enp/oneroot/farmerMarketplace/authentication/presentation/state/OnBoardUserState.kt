package enp.oneroot.farmerMarketplace.authentication.presentation.state

import enp.oneroot.farmerMarketplace.authentication.presentation.modal.LoginUser

data class OnBoardUserState(
	val user: LoginUser = LoginUser(),
)
