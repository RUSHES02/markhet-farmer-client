package com.example.markhetfarmerclient.authentication.presentation.state

import com.example.markhetfarmerclient.authentication.presentation.modal.LoginUser

data class OnBoardUserState(
	val user: LoginUser = LoginUser(),
)
