package com.example.markhetfarmerclient.home.presentation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.ShimmerEffect
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.crops.domain.modal.toCropInfoUi
import com.example.markhetfarmerclient.home.presentation.components.RTHButton
import com.example.markhetfarmerclient.home.presentation.components.ConfirmationState
import com.example.markhetfarmerclient.home.presentation.components.CropInfoCard
import com.example.markhetfarmerclient.home.presentation.components.HomeAppbar
import com.example.markhetfarmerclient.home.presentation.components.HomeTabLayout
import com.example.markhetfarmerclient.home.presentation.components.PriceHolder
import com.example.markhetfarmerclient.home.presentation.mapper.toBuyerOverUi
import com.example.markhetfarmerclient.home.presentation.state.GetCropListState
import com.example.markhetfarmerclient.home.presentation.state.GetCropState
import com.example.markhetfarmerclient.home.presentation.state.PriceState
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans2
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import kotlin.collections.firstOrNull

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class,
	ExperimentalMaterialApi::class
)
@Composable
fun HomeScreen(
	modifier: Modifier = Modifier,
	savedCropListState: GetCropListState,
	getCropDetails: (CropTypes, String) -> Unit,
	cropState: GetCropState,
	getPrices: (CropTypes) -> Unit,
	priceState: PriceState,
	loadNextPrices: (CropTypes) -> Unit,
	toManageCropScreen: () -> Unit,
) {
	val TAG = "HomeScreen"
	var selectedTab by remember(savedCropListState) {
		mutableStateOf(savedCropListState.cropList.firstOrNull() ?: Crop())
	}
	var isLoading by remember {
		mutableStateOf(true)
	}
	LaunchedEffect(savedCropListState) {
		if (savedCropListState.loading){
			Log.d(TAG, "loading")
			isLoading = true
		}else {
			Log.d(TAG, "loading complete")
			isLoading = false
			Log.d(TAG, "SelectedCrops: ${savedCropListState}")
			selectedTab = savedCropListState.cropList.firstOrNull() ?: Crop()
			Log.d(TAG, "SelectedTab${selectedTab}")
		}
	}
	var cropDetails by remember(cropState) {
		mutableStateOf(GetCropState(
			loading = false,
			success = true,
			crop = cropState.crop
		))
	}
	var cropPricesState by remember(priceState) {
		mutableStateOf(priceState)
	}

	LaunchedEffect(selectedTab) {
		Log.d(TAG, "Get Prices1.1: ${priceState.priceList}")
		Log.d(TAG, "Get Prices1.2: $selectedTab")
		if (savedCropListState.cropList.isEmpty()) return@LaunchedEffect
		getCropDetails(selectedTab.cropType!!, selectedTab.cropId!!)
		getPrices(selectedTab.cropType!!)
	}
	
	LaunchedEffect(priceState) {
		Log.d(TAG, "Get Prices4: ${priceState.priceList}")
		if (priceState.success){
			cropPricesState = priceState
			Log.d(TAG, "Get Prices4.2: ${cropPricesState.priceList}")
		}
	}
	Scaffold (
		topBar = {
			HomeAppbar(
				name = "Abhijaan",
				toNotifications = {}
			)
		}
	) { innerPadding ->
		Column(
			modifier = Modifier
				.background(secondaryColor2Trans2)
				.padding(innerPadding)
				.fillMaxSize(),
			verticalArrangement = Arrangement.spacedBy(16.dp),
		) {
			if (!isLoading) {
				HomeTabLayout(
					modifier = Modifier
						.fillMaxWidth(),
					cropList = savedCropListState.cropList,
					onClick = {
						selectedTab = it
					},
					addCrop = {
						toManageCropScreen()
					}
				)
				if (savedCropListState.cropList.isNotEmpty()) {
					
					Box(
						modifier = Modifier
							.fillMaxWidth()
							.padding(16.dp)
					) {
						LazyColumn(
							verticalArrangement = Arrangement.spacedBy(16.dp),
						) {
							item {
								CropInfoCard(
									modifier = Modifier
										.fillMaxWidth(),
									cropInfoUi = cropDetails.crop!!.toCropInfoUi(),
								)
							}
							
							items(cropPricesState.priceList.size) { i ->
								val priceUi = cropPricesState.priceList[i].toBuyerOverUi()
								if (i >= cropPricesState.priceList.size - 1 && !cropPricesState.endReached && !cropPricesState.isLoading) {
									loadNextPrices(selectedTab.cropType!!)
								}
								PriceHolder(
									modifier = Modifier
										.fillMaxWidth(),
									buyerOverviewUI = priceUi,
									onClick = { }
								)
							}
							
							if (cropPricesState.isLoading) {
								item {
									Box(
										modifier = Modifier
											.fillMaxWidth()
											.padding(16.dp),
										contentAlignment = Alignment.Center
									) {
										Box(
											modifier = Modifier
												.height(12.dp)
												.width(120.dp)
												.clip(RoundedCornerShape(4.dp))
												.then(ShimmerEffect())
										)
									}
								}
							}
						}
					}
				}else {
					Spacer(modifier = Modifier.size(20.dp))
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
		toManageCropScreen = {  },
	)
}