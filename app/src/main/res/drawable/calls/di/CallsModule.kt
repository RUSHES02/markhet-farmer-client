package com.oneroot.markhetbuyerclient.calls.di

import com.oneroot.markhetbuyerclient.calls.data.remote.networking.CallDataSource
import com.oneroot.markhetbuyerclient.calls.data.repository.CallsRepositoryImpl
import com.oneroot.markhetbuyerclient.calls.domain.CallsRepository
import com.oneroot.markhetbuyerclient.calls.presentation.viewModel.CallsViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val callsModule = module {
	single { CallDataSource(get()) }
	singleOf(::CallsRepositoryImpl).bind<CallsRepository>()
	viewModelOf(::CallsViewModel)
}