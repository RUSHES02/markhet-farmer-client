package com.example.markhetfarmerclient.authentication.presentation.viewModel

sealed class AuthenticationAction {
	object Login : AuthenticationAction()
	object SignUp : AuthenticationAction()
}