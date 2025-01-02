package com.example.markhetfarmerclient.authentication.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.authentication.presentation.components.CropTile
import com.example.markhetfarmerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary4
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CropSelectionScreen(
	onSubmit: (List<String>, List<String>) -> Unit,
	onBackClick: () -> Unit,
	authState: AuthenticationState,
	onSuccess: () -> Unit,
) {
	val TAG = "CropSelectionScreen"
	val cropList = listOf(
		"Tender Coconut",
		"Turmeric",
		"Banana",
		"Dry Coconut"
	)
	var selectedCrops = remember {
		mutableStateListOf<String>()
	}
	val extraCrops = listOf(
		"Rice"
	)
	val selectedExtraCrops = remember {
		mutableStateListOf<String>()
	}
	
	LaunchedEffect(authState) {
		if (authState.success){
			onSuccess()
		}
	}
	
	Column(
		modifier = Modifier
			.fillMaxSize()
			.background(surfaceColor)
			.padding(16.dp)
			.verticalScroll(rememberScrollState()),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(16.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth()
		) {
			IconButton(
				modifier = Modifier,
				onClick = {
					onBackClick()
				}
			) {
				Icon(
					imageVector = ImageVector.vectorResource(R.drawable.ic_back),
					contentDescription = "Back",
					tint = greyPrimary1
				)
			}
		}
		
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Select the crop you grow",
			style = MaterialTheme.typography.headlineMedium,
			color = greyPrimary1,
			textAlign = TextAlign.Left
		)
		
		FlowRow (
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalArrangement = Arrangement.spacedBy(20.dp)
		){
			cropList.forEachIndexed { i, crop ->
				CropTile(
					onClick = { selected ->
						if (selected) selectedCrops.add(crop)
						else selectedCrops.remove(crop)
					},
					selected = selectedCrops.contains(crop),
					name = crop,
				)
			}
			CropTile(
				onClick = { selected ->
					if (selected) selectedCrops.add("Other")
					else selectedCrops.remove("Other")
				},
				selected = selectedCrops.contains("Other"),
				name = "Other",
			)
		}
		
		if (selectedCrops.contains("Other")){
			Column(
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				Text(
					modifier = Modifier
						.fillMaxWidth(),
					text = "Select other crops from the list below",
					color = greySecondary4,
					style = MaterialTheme.typography.headlineSmall,
					textAlign = TextAlign.Left
				)
				
				FlowRow(
					modifier = Modifier
						.fillMaxWidth(),
					horizontalArrangement = Arrangement.SpaceBetween,
					verticalArrangement = Arrangement.spacedBy(20.dp)
				) {
					extraCrops.forEachIndexed { i, variety ->
						CropTile(
							onClick = { selected ->
								if (selected) selectedExtraCrops.add(variety)
								else selectedExtraCrops.remove(variety)
							},
							selected = selectedExtraCrops.contains(variety),
							name = variety,
						)
					}
				}
			}
		}
		
		Spacer(modifier = Modifier.weight(1f))
		
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Submit",
			onClick = {
				onSubmit(
					cropList,
					extraCrops
				)
			}
		)
	}
}

@Preview
@Composable
private fun CropSelectionScreenPreview(){
	CropSelectionScreen(
		onSubmit = {a, b ->  },
		onBackClick = {  },
		authState = AuthenticationState(),
		onSuccess = {  }
	)
}