package com.example.markhetfarmerclient.spalsh.domain

import com.example.markhetfarmerclient.core.domain.util.NetworkError
import com.example.markhetfarmerclient.core.domain.util.Result

interface SplashRepository {
	suspend fun verifyToken(): Result<Unit, NetworkError>
}