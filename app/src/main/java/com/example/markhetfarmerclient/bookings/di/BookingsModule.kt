package com.example.markhetfarmerclient.bookings.di

import com.example.markhetfarmerclient.bookings.data.remote.networking.BookingsDataSource
import com.example.markhetfarmerclient.bookings.data.repository.BookingsRepositoryImpl
import com.example.markhetfarmerclient.bookings.domain.BookingsRepository
import com.example.markhetfarmerclient.bookings.presentation.viewModel.BookingsViewModel
import com.example.markhetfarmerclient.bookings.presentation.viewModel.CreateBookingViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val bookingsModule = module {
	single { BookingsDataSource(get()) }
	singleOf(::BookingsRepositoryImpl).bind<BookingsRepository>()
	viewModelOf(::BookingsViewModel)
	viewModelOf(::CreateBookingViewModel)
}