package com.example.markhetfarmerclient.profile.data.remote.mapper

import com.example.markhetfarmerclient.profile.data.remote.dto.UpdateUserDto
import com.example.markhetfarmerclient.profile.domain.modal.UpdateUser

fun UpdateUserDto.toUpdateUser(): UpdateUser{
	return UpdateUser(
		message = message,
		status = status
	)
}
