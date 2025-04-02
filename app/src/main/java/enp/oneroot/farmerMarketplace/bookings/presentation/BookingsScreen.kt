package enp.oneroot.farmerMarketplace.bookings.presentation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.BuildConfig
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.farmerMarketplace.bookings.presentation.components.BookingHolderLoader
import enp.oneroot.farmerMarketplace.bookings.presentation.components.BookingsHolder
import enp.oneroot.farmerMarketplace.core.presentation.components.CropsTabLayout
import enp.oneroot.farmerMarketplace.bookings.presentation.components.SuccessDialog
import enp.oneroot.farmerMarketplace.bookings.presentation.mapper.toBookingUi
import enp.oneroot.farmerMarketplace.bookings.presentation.modals.BookingUi
import enp.oneroot.farmerMarketplace.bookings.presentation.state.BookingListState
import enp.oneroot.farmerMarketplace.bookings.presentation.state.BookingState
import enp.oneroot.farmerMarketplace.calls.presentation.state.CreateCallState
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomAppBar
import enp.oneroot.farmerMarketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropListState
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.HomeNavGraph
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun BookingsScreen(
	navController: NavHostController,
	savedCropListState: GetCropListState,
	bookingsListState: BookingListState,
	getBookings: (CropTypes) -> Unit,
	updateReservation: (String, BookingStatus) -> Unit,
	updateReservationState: BookingState,
	serviceNumberState: CreateCallState,
	createCall: (String, CropTypes, String) -> Unit,
	clearCallState: () -> Unit
) {
	val context = LocalContext.current
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	LaunchedEffect(Unit) {
		mixPanel.track("BookingsPage")
		cleverTap.pushEvent("BookingsPage", mapOf(
			"Identity" to "FARMER",
		))
	}
	
	var selectedTab by remember {
		mutableStateOf(savedCropListState.cropList.firstOrNull() ?: Crop())
	}
	var isLoading by remember {
		mutableStateOf(true)
	}
	LaunchedEffect(savedCropListState.cropList.size) {
		if (savedCropListState.loading){
			isLoading = true
		}else {
			isLoading = false
			selectedTab = savedCropListState.cropList.firstOrNull() ?: Crop()
		}
	}
	
	var bookingList by remember {
		mutableStateOf(emptyList<BookingUi>())
	}
	LaunchedEffect(bookingsListState) {
		if (bookingsListState.success) {
			bookingList = bookingsListState.bookingsList.map { it.toBookingUi(context) }
		}
	}
	
	LaunchedEffect(selectedTab) {
		if (savedCropListState.cropList.isEmpty()) return@LaunchedEffect
		getBookings(selectedTab.cropType!!)
	}
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	LaunchedEffect(updateReservationState.loading) {
		loadingIndicator = updateReservationState.loading
	}
	
	var successDialog by remember {
		mutableStateOf(false)
	}
	var tag: String = ""
	LaunchedEffect(updateReservationState.success) {
		if (updateReservationState.success){
			tag = when(updateReservationState.status){
				BookingStatus.INITIATED -> ""
				BookingStatus.PENDING -> ""
				BookingStatus.BOOKED -> context.getString(R.string.accepted)
				BookingStatus.REJECTED -> context.getString(R.string.rejected)
				BookingStatus.COMPLETED -> ""
				BookingStatus.CANCELLED -> "Cancelled"
			}
			successDialog = true
		}
	}
	
	if (successDialog){
		if (tag.isNotEmpty()) {
			SuccessDialog(
				successTag = tag,
				onDismiss = { successDialog = false },
				onFarmClick = {
					navController.navigate(HomeNavGraph) {
						popUpTo(HomeNavGraph) {
							inclusive = true
						}
					}
				}
			)
		}
	}
	
	var serviceNumber by remember(serviceNumberState) {
		mutableStateOf(serviceNumberState.phoneNumber)
	}
	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.phoneNumber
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
	
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.bookings),
				icon = R.drawable.ic_customer_sup,
				onIconClick = {
					val dialIntent = Intent(Intent.ACTION_DIAL).apply {
						data = Uri.parse("tel:${BuildConfig.CUS_SER}")
					}
					context.startActivity(dialIntent)
					mixPanel.track("CustomerService", JSONObject().apply {
						put("source", "Bookings")
					})
					cleverTap.pushEvent("CustomerService", mapOf(
						"Identity" to "FARMER",
						"source" to "Bookings"
					))
				}
			)	
		}
	) { innerPadding ->
		Box {
			Column(
				modifier = Modifier
					.background(surfaceColor)
					.padding(innerPadding)
					.fillMaxSize(),
				verticalArrangement = Arrangement.spacedBy(16.dp),
				horizontalAlignment = Alignment.CenterHorizontally
			) {
				if (!savedCropListState.loading) {
					CropsTabLayout(
						modifier = Modifier
							.fillMaxWidth(),
						cropList = savedCropListState.cropList,
						onClick = {
							selectedTab = it
						},
					)
				}
				
				if (bookingList.isEmpty()) {
					if (bookingsListState.loading) {
						BookingHolderLoader(
							modifier = Modifier
								.fillMaxWidth()
								.padding(horizontal = 16.dp),
						)
					} else {
						BookingsNotPresent(
							modifier = Modifier
						)
					}
				} else {
					LazyColumn(
						modifier = Modifier
							.fillMaxWidth()
							.padding(horizontal = 16.dp),
						verticalArrangement = Arrangement.spacedBy(4.dp),
					) {
						items(bookingList.size) {
							BookingsHolder(
								bookingUi = bookingList[it],
								modifier = Modifier,
								updateReservation = { reservationId, status ->
									updateReservation(reservationId, status)
								},
								createCall = { toId, cropType, cropId ->
									createCall(toId, cropType, cropId)
									mixPanel.track("Call", JSONObject().apply {
										put("source", "BookingHolder")
									})
									cleverTap.pushEvent("Call", mapOf(
										"Identity" to "FARMER",
										"source" to "BookingHolder",
										"BuyerId" to toId,
									))
								},
							)
						}
					}
				}
			}
			LoadingOverlay(loadingIndicator)
		}
	}
}

@Preview
@Composable
private fun BookingsNotPresent(
	modifier: Modifier = Modifier
){
	Column(
		modifier = modifier
			.width(IntrinsicSize.Min)
			.padding(horizontal = 16.dp),
		verticalArrangement = Arrangement.spacedBy(10.dp),
	) {
		Image(
			modifier = Modifier
				.width(220.dp),
			painter = painterResource(R.drawable.img_no_farms),
			contentDescription = "No Farms",
			contentScale = ContentScale.Crop
		)
		Text(
			text = stringResource(R.string.no_bookings),
			style = MaterialTheme.typography.bodyMedium,
			textAlign = TextAlign.Center,
			color = greyPrimary3
		)
	}
}