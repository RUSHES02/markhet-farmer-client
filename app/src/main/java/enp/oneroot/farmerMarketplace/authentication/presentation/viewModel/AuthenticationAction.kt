package enp.oneroot.farmerMarketplace.authentication.presentation.viewModel

sealed class AuthenticationAction {
	object Login : AuthenticationAction()
	object SignUp : AuthenticationAction()
}