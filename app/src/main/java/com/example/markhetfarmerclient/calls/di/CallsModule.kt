package com.example.markhetfarmerclient.calls.di

import com.example.markhetfarmerclient.calls.data.remote.networking.CallDataSource
import com.example.markhetfarmerclient.calls.data.repository.CallsRepositoryImpl
import com.example.markhetfarmerclient.calls.domain.CallsRepository
import com.example.markhetfarmerclient.calls.presentation.viewModel.CallsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val callsModule = module {
	single { CallDataSource(get()) }
	singleOf(::CallsRepositoryImpl).bind<CallsRepository>()
	viewModelOf(::CallsViewModel)
}