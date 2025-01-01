package com.example.markhetfarmerclient.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markhetfarmerclient.home.presentation.FarmPage
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.CustomAppBar
import com.example.markhetfarmerclient.home.domain.modal.Crop
import com.example.markhetfarmerclient.home.presentation.navigation.CreateReservationScreen
import com.example.markhetfarmerclient.home.presentation.state.GetCropState
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FarmDetailsScreen(
	cropId: String,
	cropType: CropTypes,
	getCropById: (String) -> Unit,
	cropState: GetCropState<Crop>,
	navController: NavController,
	buyerPrice: Double = 0.0,
) {
	Scaffold(
		modifier = Modifier,
		topBar = {
			CustomAppBar(
				title = "Farm Details",
				onBackClick = {
					navController.popBackStack()
				}
			)
		}
	) { innerPadding ->
		FarmPage(
			modifier = Modifier
				.fillMaxSize()
				.background(surfaceColor)
				.padding(innerPadding),
			id = cropId,
			getCropById = { id ->
				getCropById(id)
			},
			cropState = cropState,
			cropType = cropType,
			goToReservation = {
				navController
					.navigate(
						CreateReservationScreen(
							cropId = cropId,
							initialPrice = buyerPrice
						)
					)
			}
		)
	}
}

@Preview
@Composable
private fun FarmDetailsScreenPreview() {
	FarmDetailsScreen(
		cropId = "",
		cropType = CropTypes.TENDER_COCONUT,
		getCropById = { },
		cropState = GetCropState<Crop>(),
		navController = rememberNavController(),
		buyerPrice = 5.30
	)
}