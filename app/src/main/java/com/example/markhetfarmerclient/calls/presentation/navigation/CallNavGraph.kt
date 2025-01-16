package com.example.markhetfarmerclient.calls.presentation.navigation

import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.calls.presentation.CallLogScreen
import com.example.markhetfarmerclient.mainContainer.presentation.navigation.CallNavGraph
import com.example.markhetfarmerclient.calls.presentation.viewModel.CallsViewModel
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.callNavGraph(
	navController: NavHostController
){
	navigation<CallNavGraph>(
		startDestination = CallLog,
	){
		composable<CallLog> {
			val callsViewModel: CallsViewModel = it.sharedViewModel<CallsViewModel>(navController)
			val callRecordsState = callsViewModel.callRecordState.collectAsState().value
			val serviceNumberState = callsViewModel.serviceCallState.collectAsState().value
			CallLogScreen(
				callRecordsState = callRecordsState,
				getCallRecord = callsViewModel::getCallRecords,
				serviceNumberState = serviceNumberState,
				createCall = { toId, cropType, cropId ->
					callsViewModel.createCall(
						toId = toId,
						cropType = cropType,
						cropId = cropId
					)
				},
				clearServiceNumber = callsViewModel::clearServiceState
			)
		}
	}
}

@Serializable
object CallLog