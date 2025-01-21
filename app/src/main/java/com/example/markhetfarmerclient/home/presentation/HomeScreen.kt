package com.example.markhetfarmerclient.home.presentation

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.authentication.presentation.components.CropTile
import com.example.markhetfarmerclient.calls.presentation.state.ServiceNumState
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.domain.modal.Farmer
import com.example.markhetfarmerclient.core.presentation.components.ShimmerEffect
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.home.presentation.components.CropInfoCard
import com.example.markhetfarmerclient.home.presentation.components.HomeAppbar
import com.example.markhetfarmerclient.home.presentation.components.HomeTabLayout
import com.example.markhetfarmerclient.home.presentation.components.PriceHolder
import com.example.markhetfarmerclient.home.presentation.mapper.toBuyerOverUi
import com.example.markhetfarmerclient.home.presentation.state.CropState
import com.example.markhetfarmerclient.home.presentation.state.GetCropListState
import com.example.markhetfarmerclient.home.presentation.state.GetCropState
import com.example.markhetfarmerclient.home.presentation.state.PriceState
import com.example.markhetfarmerclient.ui.theme.greyPrimary2
import com.example.markhetfarmerclient.ui.theme.greyPrimary3
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans2
import com.example.markhetfarmerclient.ui.theme.surfaceColor
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import kotlin.collections.firstOrNull

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class,
	ExperimentalMaterialApi::class
)
@Composable
fun HomeScreen(
	modifier: Modifier = Modifier,
	farmer: Farmer,
	savedCropListState: GetCropListState,
	getCropDetails: (CropTypes, String) -> Unit,
	updateCrop: (SuperCrop) -> Unit,
	updateCropState: CropState,
	cropState: GetCropState,
	getPrices: (CropTypes) -> Unit,
	priceState: PriceState,
	loadNextPrices: (CropTypes) -> Unit,
	toManageCropScreen: () -> Unit,
	serviceNumberState: ServiceNumState,
	createCall: (String, CropTypes) -> Unit,
	clearServiceNumState: () -> Unit
) {
	val TAG = "HomeScreen"
	LaunchedEffect(farmer) {
		Log.d(TAG,"getFarmerDetails $farmer")
	}
	val context = LocalContext.current
	var selectedTab by remember() {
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
			Log.d(TAG, "SavedCrops: ${savedCropListState.cropList}")
		}
	}
	var cropDetailsState by remember(cropState) {
		mutableStateOf(cropState)
	}
	var cropPricesState by remember(priceState) {
		mutableStateOf(priceState)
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
	var serviceNumber by remember(serviceNumberState) {
		mutableStateOf(serviceNumberState.data)
	}
	LaunchedEffect(serviceNumberState) {
		if (serviceNumberState.success) {
			serviceNumber = serviceNumberState.data
			val dialIntent = Intent(Intent.ACTION_DIAL).apply {
				data = Uri.parse("tel:$serviceNumber")
			}
			context.startActivity(dialIntent)
			clearServiceNumState()
		}
	}
	LaunchedEffect(serviceNumberState.loading) {
		loadingIndicator = serviceNumberState.loading
	}
	LaunchedEffect(cropState.loading) {
		loadingIndicator = cropState.loading
	}
	LaunchedEffect(updateCropState.loading) {
		loadingIndicator = updateCropState.loading
	}
	Scaffold(
		topBar = {
			HomeAppbar(
				name = farmer.name ?: "",
				toNotifications = {},
			)
		}
	) { innerPadding ->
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
					cropList = savedCropListState.cropList,
					onClick = {
						selectedTab = if (it != null) {
							it
						}else {
							Crop()
						}
					},
					addCrop = {
						toManageCropScreen()
					},
					extraCrops = farmer.extraCrops.isNotEmpty()
				)
				if (selectedTab.cropType == null){
					ComingSoonCrops(
						modifier = Modifier
							.fillMaxWidth(),
						extraCrops = farmer.extraCrops
					)
				}else if (savedCropListState.cropList.isNotEmpty()) {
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
											Log.d(TAG, "updateCrop: $crop")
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
								PriceHolder(
									modifier = Modifier
										.fillMaxWidth(),
									buyerOverviewUI = priceUi,
									onCall = {toId, cropType ->
										createCall(toId, cropType)
									}
								)
							}
							
							if (cropPricesState.isLoading) {
								Log.d(TAG, "priceLoading: ${cropPricesState.isLoading}")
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
				}else if(!cropPricesState.isLoading) {
					Box(
						modifier = Modifier
							.fillMaxWidth()
							.clip(RoundedCornerShape(20f))
							.background(surfaceColor),
						contentAlignment = Alignment.Center
					){
						BuyersNotPresent()
					}
				}
			}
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
		priceState = PriceState(),
		loadNextPrices = { },
		toManageCropScreen = { },
		updateCrop = { },
		farmer = Farmer(),
		serviceNumberState = ServiceNumState(),
		createCall = { a, b -> },
		clearServiceNumState = { },
		updateCropState = CropState(),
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
			
			extraCrops.forEach{ extraCrop ->
				CropTile(
					onClick = {},
					selected = false,
					name = extraCrop,
					other = true
				)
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