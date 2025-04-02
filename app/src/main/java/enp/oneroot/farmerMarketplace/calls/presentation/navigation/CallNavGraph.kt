package enp.oneroot.farmerMarketplace.calls.presentation.navigation

import androidx.compose.runtime.collectAsState
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import enp.oneroot.farmerMarketplace.calls.presentation.CallLogScreen
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.CallNavGraph
import enp.oneroot.farmerMarketplace.calls.presentation.viewModel.CallsViewModel
import enp.oneroot.farmerMarketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.farmerMarketplace.core.presentation.navigation.sharedViewModel
import kotlinx.serialization.Serializable

fun NavGraphBuilder.callNavGraph(
	navController: NavHostController,
	notificationRoute: NotificationRoutes? = null
){
	navigation<CallNavGraph>(
		startDestination = CallLog,
	){
		composable<CallLog> {
			val callsViewModel: CallsViewModel = it.sharedViewModel<CallsViewModel>(navController)
			val callRecordsState = callsViewModel.callRecordState.collectAsState().value
			val callState = callsViewModel.serviceCallState.collectAsState().value
			CallLogScreen(
				callRecordsState = callRecordsState,
				getCallRecord = callsViewModel::getCallRecords,
				refreshCallRecord = callsViewModel::refreshCallRecords,
				serviceNumberState = callState,
				createCall = { toId, cropType, cropId ->
					callsViewModel.createCall(
						toId = toId,
						cropType = cropType,
						cropId = cropId
					)
				},
				clearCallState = callsViewModel::clearServiceState
			)
		}
	}
}

@Serializable
object CallLog