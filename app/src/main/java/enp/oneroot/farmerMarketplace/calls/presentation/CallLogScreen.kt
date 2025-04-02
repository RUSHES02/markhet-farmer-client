package enp.oneroot.farmerMarketplace.calls.presentation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.BuildConfig
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.calls.presentation.components.CallHolder
import enp.oneroot.farmerMarketplace.calls.presentation.components.CallHolderLoader
import enp.oneroot.farmerMarketplace.calls.presentation.mapper.toCallHolderUi
import enp.oneroot.farmerMarketplace.calls.presentation.state.CallRecordState
import enp.oneroot.farmerMarketplace.calls.presentation.state.ServiceNumState
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomAppBar
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CallLogScreen(
	callRecordsState: CallRecordState,
	getCallRecord: () -> Unit,
	refreshCallRecord: () -> Unit,
	serviceNumberState: ServiceNumState,
	createCall: (String, CropTypes, String) -> Unit,
	clearCallState: () -> Unit
) {
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	
	LaunchedEffect(Unit) {
		mixPanel.track("CallLogPage")
		cleverTap.pushEvent("CallLogPage", mapOf(
			"Identity" to "FARMER",
		))
	}
	var callRecordList = remember(callRecordsState.calls) {
		mutableStateOf(
			callRecordsState
				.calls
				.sortedByDescending { it.createdAt }
		)
	}
	val lazyListState = rememberLazyListState()
	var serviceNumber by remember(serviceNumberState) {
		mutableStateOf(serviceNumberState.data)
	}
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.data
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearCallState()
		}
	}
	LaunchedEffect(serviceNumberState.loading) {
		loadingIndicator = serviceNumberState.loading
	}
	
	var isRefreshing by remember{mutableStateOf(false)}
	val pullToRefreshState = rememberPullToRefreshState()
	LaunchedEffect(pullToRefreshState) {
		if (pullToRefreshState.isAnimating) {
			isRefreshing = true
		}
	}
var loadingIndicator by remember {
		mutableStateOf(false)
	}
	LaunchedEffect(callState) {
		if (callState.success) {
			mixPanel.track("CustomerService", JSONObject().apply {
				put("source", "CallLog")
			})
			cleverTap.pushEvent("CustomerService", mapOf(
				"Identity" to "FARMER",
				"source" to "CallLog"
			))
			serviceNumber = callState.phoneNumber
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearCallState()
		}
	}
	LaunchedEffect(serviceNumberState.loading) {
		loadingIndicator = serviceNumberState.loading
	}
	val today = LocalDate.now()
	val yesterday = today.minusDays(1)
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.calls),
				onBackClick = {
				
				},
			)
		}
	) { innerPadding ->
		Box(
			modifier = Modifier
				.fillMaxSize()
				.padding(innerPadding)
				.background(surfaceColor)
		) {
			PullToRefreshBox(
				isRefreshing = isRefreshing,
				onRefresh = {
					mixPanel.track("PullToRefresh")
					cleverTap.pushEvent("PullToRefresh", mapOf(
						"Identity" to "FARMER",
					))
					refreshCallRecord()
				},
				state = pullToRefreshState,
				indicator = {
					Indicator(
						modifier = Modifier.align(Alignment.TopCenter),
						isRefreshing = isRefreshing,
						containerColor = surfaceColor,
						color = secondaryColor1,
						state = pullToRefreshState
					)
				},
			) {
				LazyColumn(
					state = lazyListState,
					modifier = Modifier
						.fillMaxWidth()
						.padding(horizontal = 16.dp),
					verticalArrangement = Arrangement.spacedBy(24.dp),
				) {
					item {
						CustomButton(
							modifier = Modifier
								.fillMaxWidth(),
							text = stringResource(R.string.problem_call_us),
							onClick = {
								val dialIntent = Intent(Intent.ACTION_DIAL).apply {
									data = Uri.parse("tel:${BuildConfig.CUS_SER}")
								}
								context.startActivity(dialIntent)
								mixPanel.track("CustomerService", JSONObject().apply {
									put("source", "CallLog")
								})
								cleverTap.pushEvent("CustomerService", mapOf(
									"Identity" to "FARMER",
									"source" to "CallLog",
								))
							},
							icon = R.drawable.ic_customer_sup
						)
					}
					
					items(callRecordList.value.size) { i ->
						val call = callRecordList.value[i].toCallHolderUi(context)
						val callDate = call.date
						
						if (i == 0 || callRecordList.value[i - 1].toCallHolderUi(context).date != callDate) {
							Text(
								text = when (callDate) {
									today -> stringResource(R.string.today)
									yesterday -> stringResource(R.string.yesterday)
									else -> callDate!!.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy"))
								},
								style = MaterialTheme.typography.titleSmall,
								modifier = Modifier
									.fillMaxWidth(),
								color = greyPrimary1
							)
							
							Spacer(modifier = Modifier.size(16.dp))
						}
						
						if (i >= callRecordsState.calls.size - 1 && !callRecordsState.endReached && !callRecordsState.isLoading) {
							getCallRecord()
						}
						
						CallHolder(
							modifier = Modifier
								.fillMaxWidth(),
							callHolderUi = call,
							createCall = { toId, cropType, cropId ->
								createCall(toId, cropType, cropId)
								mixPanel.track("Call", JSONObject().apply {
									put("source", "CallHolder")
								})
								cleverTap.pushEvent("Call", mapOf(
									"Identity" to "FARMER",
									"source" to "CallHolder",
									"BuyerId" to toId,
								))
							},
						)
					}
					
					if (callRecordsState.isLoading) {
						item {
							CallHolderLoader(
								modifier = Modifier
									.fillMaxWidth()
							)
						}
					}
					if (callRecordList.value.isEmpty() && !callRecordsState.isLoading) {
						item {
						
						}
					}
				}
			}
			LoadingOverlay(loadingIndicator)
		}
	}
}