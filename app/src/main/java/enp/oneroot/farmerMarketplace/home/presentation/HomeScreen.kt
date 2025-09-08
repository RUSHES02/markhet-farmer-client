package enp.oneroot.farmerMarketplace.home.presentation

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.authentication.presentation.components.CropTile
import enp.oneroot.farmerMarketplace.calls.presentation.state.CreateCallState
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.domain.modal.Farmer
import enp.oneroot.farmerMarketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.farmerMarketplace.core.presentation.components.ShimmerEffect
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.presentation.components.CropInfoCard
import enp.oneroot.farmerMarketplace.home.presentation.components.HomeAppbar
import enp.oneroot.farmerMarketplace.home.presentation.components.HomeTabLayout
import enp.oneroot.farmerMarketplace.home.presentation.components.PriceHolder
import enp.oneroot.farmerMarketplace.home.presentation.mapper.toBuyerOverUi
import enp.oneroot.farmerMarketplace.home.presentation.state.BuyerListState
import enp.oneroot.farmerMarketplace.home.presentation.state.CropState
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropListState
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropState
import enp.oneroot.farmerMarketplace.home.presentation.state.FarmsState
import enp.oneroot.farmerMarketplace.notification.presentation.components.BuyerNotification
import enp.oneroot.farmerMarketplace.notification.presentation.state.BuyerNotiState
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary2
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject
import kotlin.collections.firstOrNull

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class,
	ExperimentalMaterialApi::class
)
@Composable
fun HomeScreen(
	modifier: Modifier = Modifier,
	farmer: Farmer,
	isFirstSession: Boolean,
	savedCropListState: GetCropListState,
	farmsState: FarmsState,
	getCropDetails: (CropTypes, String) -> Unit,
	updateCrop: (SuperCrop) -> Unit,
	updateCropState: CropState,
	clearCropState: () -> Unit,
	cropState: GetCropState,
	getPrices: (CropTypes) -> Unit,
	priceState: BuyerListState,
	loadNextPrices: (CropTypes) -> Unit,
	toManageCropScreen: () -> Unit,
	callState: CreateCallState,
	createCall: (String, CropTypes, String) -> Unit,
	clearCallState: () -> Unit,
	deepLinkBuyerId: String? = null,
	getBuyerRecom: (String) -> Unit,
	buyerRecomState: BuyerNotiState,
	toMarketPrices: () -> Unit,
	showMarketPrices: Boolean
) {
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	LaunchedEffect(isFirstSession) {
		mixPanel.track("HomePage", JSONObject().apply {
			put("firstSession", isFirstSession)
		})
		cleverTap.pushEvent("HomePage", mapOf(
			"Identity" to "FARMER",
			"firstSession" to isFirstSession
		))
	}
	val context = LocalContext.current
	
//	val permissionNotification = Manifest.permission.POST_NOTIFICATIONS
	val allPermissions = rememberMultiplePermissionsState(
		listOf(
			Manifest.permission.POST_NOTIFICATIONS
		)
	)
//	var isPostNotificationGranted by remember {
//		mutableStateOf(
//			ContextCompat.checkSelfPermission(context, permissionNotification) == PackageManager.PERMISSION_GRANTED
//		)
//	}
	LaunchedEffect(Unit) {
		Log.d("HomeScreen", "FCM permission: ${allPermissions.allPermissionsGranted}")
		if (!allPermissions.allPermissionsGranted){
			allPermissions.launchMultiplePermissionRequest()
		}
	}
	
	var selectedTab by remember {
		mutableStateOf(savedCropListState.cropList.firstOrNull() ?: Crop())
	}
	var isLoading by remember {
		mutableStateOf(true)
	}
	LaunchedEffect(savedCropListState.cropList.size) {
		Log.d("HomeScreen", "SavedCropList: ${savedCropListState.cropList}")
		if (savedCropListState.loading){
			isLoading = true
			Log.d("HomeScreen", "SavedCropList true: ${savedCropListState.cropList}")
		}else {
			isLoading = false
			Log.d("HomeScreen", "SavedCropList false: ${savedCropListState.cropList}")
			selectedTab = savedCropListState.cropList.firstOrNull() ?: Crop()
		}
	}
	var cropDetailsState by remember(cropState) {
		mutableStateOf(cropState)
	}
	var cropPricesState by remember(priceState) {
		mutableStateOf(priceState)
	}

	LaunchedEffect(cropPricesState) {
		Log.d("HomeScreen", "PriceState: ${cropPricesState.priceList}")
	}
	var expandedCard by remember {
		mutableIntStateOf(-1)
	}
	
	LaunchedEffect(priceState) {
		Log.d("HomeScreen", "PriceState2: ${priceState.priceList}")
	}
	LaunchedEffect(selectedTab) {
		if (selectedTab.cropType != null) {
			if (savedCropListState.cropList.isEmpty()) return@LaunchedEffect
			getCropDetails(selectedTab.cropType!!, selectedTab.cropId!!)
			getPrices(selectedTab.cropType!!)
		}
	}
	
	LaunchedEffect(cropState) {
		if (cropState.success) {
			cropDetailsState = cropState
		}
	}
	
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	var serviceNumber by remember(callState) {
		mutableStateOf(callState.phoneNumber)
	}
	LaunchedEffect(callState) {
		if (callState.success) {
			serviceNumber = callState.phoneNumber
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearCallState()
		}
	}
	LaunchedEffect(callState.loading) {
		loadingIndicator = callState.loading
	}
	LaunchedEffect(updateCropState.loading) {
		loadingIndicator = farmsState.loading
	}
	LaunchedEffect(farmsState.success) {
		if (farmsState.success){
			if (savedCropListState.cropList.isNotEmpty()) {
				getCropDetails(selectedTab.cropType!!, selectedTab.cropId!!)
			}
		}
	}
	LaunchedEffect(cropState.loading) {
		loadingIndicator = cropState.loading
	}
	LaunchedEffect(updateCropState.loading) {
		loadingIndicator = updateCropState.loading
	}
	LaunchedEffect(updateCropState.success) {
		if (updateCropState.success){
			Toast.makeText(context, "Crop Details updated successfully", Toast.LENGTH_SHORT).show()
			clearCropState()
		}
	}
	
	var buyerRecommendationId by remember(deepLinkBuyerId) {
		mutableStateOf(deepLinkBuyerId)
	}
	var buyerNotificationDialog by remember {
		mutableStateOf(false)
	}
	var buyerRecommendationState by remember(buyerRecomState) {
		mutableStateOf(buyerRecomState)
	}
	LaunchedEffect(buyerRecommendationState.loading) {
		loadingIndicator = buyerRecommendationState.loading
	}
	LaunchedEffect(deepLinkBuyerId) {
		if (!deepLinkBuyerId.isNullOrBlank()){
			buyerRecommendationId = deepLinkBuyerId
			getBuyerRecom(buyerRecommendationId!!)
		}
	}
	LaunchedEffect(buyerRecomState) {
		buyerRecommendationState = buyerRecomState
	}
	LaunchedEffect(buyerRecommendationState) {
		Log.d("HomeScreen", "DeepLink(Buyer)3: ${buyerRecommendationState.success}")
		if (buyerRecommendationState.success) {
			buyerNotificationDialog = true
			selectedTab = savedCropListState.cropList
				.find {
					it.cropType == buyerRecommendationState.data?.cropType
				} ?: Crop()
			Log.d("HomeScreen", "DeepLink(Buyer)4: $buyerRecommendationId")
		}
	}
	if (buyerNotificationDialog) {
		BuyerNotification(
			onDismiss = {
				buyerNotificationDialog = false
				buyerRecommendationId = null
			},
			onCall = { toId, cropType ->
				createCall(
					toId,
					cropType,
					cropDetailsState.crop!!.cropId
				)
				Log.d("HomeScreen", "DeepLink(Buyer)6: $toId")
				mixPanel.track("Call", JSONObject().apply {
					put("source", "Recommendation")
				})
				cleverTap.pushEvent("Call", mapOf(
					"Identity" to "FARMER",
					"source" to "Recommendation",
					"BuyerId" to toId,
				))
			},
			buyerOverviewUI =   buyerRecommendationState.data!!.toBuyerOverUi(context),
			cropType = selectedTab.cropType
		)
	}
	
	Scaffold(
		topBar = {
			HomeAppbar(
				name = farmer.name ?: "",
				toMarketPrices = {
					toMarketPrices()
				},
				showMarketPrices = showMarketPrices
			)
		}
	) { innerPadding ->
		Box {
			Column(
				modifier = Modifier
					.background(secondaryColor2Trans2)
					.padding(top = innerPadding.calculateTopPadding())
					.fillMaxSize(),
				verticalArrangement = Arrangement.spacedBy(16.dp),
			) {
				if (!isLoading) {
					HomeTabLayout(
						modifier = Modifier
							.fillMaxWidth(),
						crops = savedCropListState.cropList,
						onClick = {
							selectedTab = if (it != null) {
								it
							} else {
								Crop()
							}
						},
						addCrop = {
							toManageCropScreen()
						},
						extraCrops = farmer.extraCrops.isNotEmpty(),
						selectedCrop = selectedTab
					)
					if (selectedTab.cropType == null) {
						ComingSoonCrops(
							modifier = Modifier
								.fillMaxWidth(),
							extraCrops = farmer.extraCrops
						)
					} else if (savedCropListState.cropList.isNotEmpty()) {
						Box(
							modifier = Modifier
								.fillMaxWidth()
								.padding(16.dp)
						) {
							LazyColumn(
								verticalArrangement = Arrangement.spacedBy(16.dp),
							) {
								if (!cropDetailsState.loading) {
									item {
										CropInfoCard(
											modifier = Modifier
												.fillMaxWidth(),
											superCrop = cropDetailsState.crop!!,
											updateCrop = { crop ->
												Log.d("HomeScreen", "createHarvestHistory: $crop")
												updateCrop(crop)
											}
										)
									}
								}
								
								items(cropPricesState.priceList.size) { i ->
									val priceUi = cropPricesState.priceList[i].toBuyerOverUi(context)
									if (i >= cropPricesState.priceList.size - 1 && !cropPricesState.endReached && !cropPricesState.isLoading) {
										loadNextPrices(selectedTab.cropType!!)
									}
									Log.d("HomeScreen", "BuyerScore: ${cropPricesState.priceList[i].score}")
									if (priceUi.isActive) {
										PriceHolder(
											modifier = Modifier
												.fillMaxWidth(),
											buyerOverviewUi = priceUi,
											onCall = { toId, cropType ->
												Log.d("homeScreen", "createCall: $cropType")
												createCall(
													toId,
													cropType,
													cropDetailsState.crop!!.cropId
												)
												mixPanel.track("Call", JSONObject().apply {
													put("source", "Home")
												})
											},
											onClick = {
												buyerNotificationDialog = true
												buyerRecommendationState = BuyerNotiState(
													data = cropPricesState.priceList[i]
												)
											},
											expandable = true,
											onExpand = { expanded ->
												expandedCard = if (!expanded) i else -1
											},
											expanded = expandedCard == i,
											cropType = selectedTab.cropType
										)
									}
								}
								
								if (cropPricesState.isLoading) {
									Log.d("HomeScreen", "Loading")
									item {
										Box(
											modifier = Modifier
												.height(50.dp)
												.fillMaxWidth()
												.clip(RoundedCornerShape(4.dp))
												.then(ShimmerEffect())
										)
									}
								}
							}
						}
					} else if (!cropPricesState.isLoading) {
						Box(
							modifier = Modifier
								.fillMaxWidth()
								.clip(RoundedCornerShape(20f))
								.background(surfaceColor),
							contentAlignment = Alignment.Center
						) {
							BuyersNotPresent()
						}
					}
				}
			}
			
			LoadingOverlay(loadingIndicator)
		}
	}
}

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Preview
@Composable
private fun HomeScreenPreview() {
	HomeScreen(
		savedCropListState = GetCropListState(),
		getCropDetails = { a, b -> },
		getPrices = { },
		modifier = Modifier,
		cropState = GetCropState(),
		priceState = BuyerListState(),
		loadNextPrices = { },
		toManageCropScreen = { },
		updateCrop = { },
		clearCropState = {},
		farmer = Farmer(),
		callState = CreateCallState(),
		createCall = { a, b, c -> },
		clearCallState = { },
		updateCropState = CropState(),
		isFirstSession = false,
		farmsState = FarmsState(),
		deepLinkBuyerId = "TODO()",
		getBuyerRecom = { },
		buyerRecomState = BuyerNotiState(),
		toMarketPrices = {},
		showMarketPrices = false
	)
}

@Composable
private fun BuyersNotPresent(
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
			text = stringResource(R.string.no_buyers),
			style = MaterialTheme.typography.bodyMedium,
			textAlign = TextAlign.Center,
			color = greyPrimary3
		)
	}
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ComingSoonCrops(
	modifier: Modifier = Modifier,
	extraCrops: List<String>
){
	Box(
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(surfaceColor),
		contentAlignment = Alignment.Center
	){
		Column(
			modifier = modifier
				.width(IntrinsicSize.Min)
				.padding(horizontal = 16.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		){
			Text(
				text = stringResource(R.string.currently_unavailable),
				style = MaterialTheme.typography.headlineSmall,
				color = greyPrimary2
			)
			FlowRow(
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceEvenly,
				verticalArrangement = Arrangement.spacedBy(20.dp)
			) {
				extraCrops.forEach { extraCrop ->
					CropTile(
						onClick = {},
						selected = false,
						name = extraCrop,
						other = true
					)
				}
			}
			
			Text(
				text = stringResource(R.string.coming_soon_msg),
				style = MaterialTheme.typography.bodyMedium,
				textAlign = TextAlign.Center,
				color = greyPrimary3
			)
		}
	}
}