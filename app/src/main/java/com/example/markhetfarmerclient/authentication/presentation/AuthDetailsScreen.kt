package com.example.markhetfarmerclient.authentication.presentation

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.authentication.domain.modal.PincodeInfo
import com.example.markhetfarmerclient.authentication.presentation.components.CropTile
import com.example.markhetfarmerclient.authentication.presentation.state.AuthenticationState
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.core.presentation.components.CustomDropDown
import com.example.markhetfarmerclient.core.presentation.components.CustomTextField
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary4
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AuthDetailsScreen(
	onRegisterClick: (String, String, String, List<String>, List<String>) -> Unit,
	getPincodeInfo: (String) -> Unit,
	villageList: List<PincodeInfo> = emptyList(),
	authState: AuthenticationState,
	onSuccess: () -> Unit,
) {
	val TAG = "UserDetailsScreen"
//	var authActionType: AuthActionType = if (authState.auth.status == 404) AuthActionType.SIGN_UP else AuthActionType.LOGIN
	
	var name by remember { mutableStateOf("") }
	var errorName by remember { mutableStateOf("") }
	var pincode by remember { mutableStateOf("") }
	var village by remember { mutableStateOf("") }
	var errorVillage by remember { mutableStateOf("") }
	
	LaunchedEffect(pincode) {
		Log.d(TAG, "Pincode: $pincode")
		if (pincode.length == 6) {
			getPincodeInfo(pincode)
			Log.d(TAG, "Pincode: $pincode fetched")
		}
	}
	
	val cropList = listOf(
		"Tender Coconut",
		"Turmeric",
		"Banana",
		"Dry Coconut"
	)
	var selectedCrops = remember {
		mutableStateListOf<String>()
	}
	var errorCrops by remember {
		mutableStateOf("")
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
				
				}
			) {
			}
		}
		
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Enter your personal details",
			style = MaterialTheme.typography.headlineMedium,
			color = greyPrimary1,
			textAlign = TextAlign.Left
		)
		
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = "We will use these details to create your account",
			color = greySecondary4,
			style = MaterialTheme.typography.headlineSmall,
			textAlign = TextAlign.Left
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = name,
			error = errorName,
			onValueChange = { name = it },
			label = "Name",
			placeholder = "Enter Your Name"
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = pincode,
			onValueChange = {
				if (it.length <= 6)
					pincode = it
			},
			label = "Pin Code",
			placeholder = "Pin Code",
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		CustomDropDown(
			menuList = villageList.map { it.village.toString() },
			onValueChange = {
				village = it
			},
			error = errorVillage,
			label = "Village",
			search = true
		)
		
		
		Text(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Select the crop you grow",
			style = MaterialTheme.typography.headlineMedium,
			color = greyPrimary1,
			textAlign = TextAlign.Left
		)
		if (errorCrops.isNotEmpty()) {
			Text(
				modifier = Modifier
					.fillMaxWidth()
					.wrapContentHeight()
					.padding(),
				text = errorCrops,
				style = MaterialTheme.typography.bodySmall,
				color = dangerColor
			)
		}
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
			text = "Registers",
			onClick = {
				errorName = if (name.isEmpty()) {
					"Please enter your name"
				}else {
					""
				}
				errorVillage = if (village.isEmpty()) {
					"Please enter the farm village"
				}else {
					""
				}
				errorCrops = if (selectedCrops.isEmpty()) {
					"Please select a crop that you grow"
				}else {
					""
				}
				
				if (errorName.isEmpty() && errorVillage.isEmpty() && errorCrops.isEmpty()) {
					onRegisterClick(
						name,
						pincode,
						village,
						selectedCrops,
						selectedExtraCrops
					)
				}
			}
		)
	}
}

@Preview
@Composable
private fun AuthDetailsScreenPreview() {
	AuthDetailsScreen(
		onRegisterClick = { a, b, c, d, e -> },
		getPincodeInfo = { },
		villageList = emptyList(),
		authState = AuthenticationState(),
		onSuccess = {  },
	)
}