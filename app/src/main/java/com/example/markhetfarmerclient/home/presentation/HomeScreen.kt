package com.example.markhetfarmerclient.home.presentation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.home.presentation.components.HomeAppbar
import com.example.markhetfarmerclient.home.presentation.components.HomeTabLayout
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans2
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.home.presentation.components.ConfirmationButton
import com.example.markhetfarmerclient.home.presentation.components.CropInfoCard

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class,
	ExperimentalMaterialApi::class
)
@Composable
fun HomeScreen(
	modifier: Modifier = Modifier,
) {
	val cropList = listOf(
		CropTypes.TENDER_COCONUT,
		CropTypes.TURMERIC,
		CropTypes.DRY_COCONUT,
		CropTypes.BANANA,
		CropTypes.TENDER_COCONUT,
		CropTypes.TURMERIC,
		CropTypes.DRY_COCONUT,
		CropTypes.BANANA
	)
	
	var selectedTab by remember {
		mutableStateOf(cropList.first())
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
				.fillMaxHeight()
				.fillMaxWidth()
		) {
			HomeTabLayout(
				modifier = Modifier
					.fillMaxWidth(),
				cropList = cropList,
				onClick = {
					selectedTab = it
				}
			)
			
			Box(
				modifier = Modifier
					.fillMaxSize()
					.padding(16.dp)
			){
				CropInfoCard(
					modifier = Modifier
						.fillMaxWidth()
				)
				when (selectedTab){
					CropTypes.TENDER_COCONUT -> {
					}
					CropTypes.DRY_COCONUT -> {
					
					}
					CropTypes.TURMERIC -> {
					
					}
					CropTypes.BANANA -> {
					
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
	)
}