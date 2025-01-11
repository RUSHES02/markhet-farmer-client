package com.example.markhetfarmerclient.home.presentation.questions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.core.presentation.components.ButtonType
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.core.presentation.components.CustomDropDown
import com.example.markhetfarmerclient.core.presentation.components.CustomTextField
import com.example.markhetfarmerclient.core.presentation.components.NumController
import com.example.markhetfarmerclient.core.presentation.utils.DateCalculator
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.DryCoconutOptions
import com.example.markhetfarmerclient.home.presentation.components.RadioSelectContainer
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary1
import com.example.markhetfarmerclient.ui.theme.greyTertiary2
import com.example.markhetfarmerclient.ui.theme.secondaryColor1

@Composable
fun DryCoconutQuestionContainer(
	dryCoconut: DryCoconut,
	updateCrop: (SuperCrop) -> Unit
){
	var dryCoconutObject by remember {
		mutableStateOf(dryCoconut)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	
	Box(
	
	){
		if (slide == 1){
			DryCoconutStep1Questions(
				onNext = { variety, ready, trees, nuts, days, cutCycle ->
					dryCoconutObject = dryCoconutObject.copy(
						variety = variety,
						numberOfTrees = if (trees == 0) null else trees,
						nextHarvestDate = DateCalculator.addDaysToToday(days.toLong()),
						generalHarvestCycleInDays = if (cutCycle == 0) null else cutCycle
					)
					slide = 2
				},
				dryCoconut = dryCoconutObject
			)
		}else if (slide == 2){
			DryCoconutStep2Questions(
				onSubmit = { withHusk, price ->
					dryCoconutObject = dryCoconutObject.copy(
						isWithHusk = withHusk,
						isWithSemiHusk = !withHusk,
						price = if (price == 0) null else price,
					)
					updateCrop(dryCoconut)
				},
				onBack = {
					slide = 1
				},
				dryCoconut = dryCoconut
			)
		}
	}
}

@Composable
private fun DryCoconutStep1Questions(
	onNext: (String, Boolean, Int,  Int, Int, Int) -> Unit,
	dryCoconut: DryCoconut
){
	
	val TAG = "DCStep1Questions"
	var tcVariety by remember {
		mutableStateOf(if(dryCoconut.variety == null) "" else dryCoconut.variety)
	}
	var errorVariety by remember {
		mutableStateOf("")
	}
	val harvestReadyOptions = listOf(
		"Yes", "No"
	)
	var harvestReady by remember {
		mutableIntStateOf(-1)
	}
	var errorHarvestReady by remember {
		mutableStateOf("")
	}
	var numberOfTrees by remember {
		mutableStateOf(if(dryCoconut.numberOfTrees == null) "" else dryCoconut.numberOfTrees.toString())
	}
	var errorTrees by remember {
		mutableStateOf("")
	}
	var numberOfNuts by remember {
		mutableStateOf(if(dryCoconut.numberOfTrees == null) "" else dryCoconut.numberOfTrees.toString())
	}
	var errorNuts by remember {
		mutableStateOf("")
	}
	var readyInDays by remember {
		mutableIntStateOf(0)
	}
	var errorDays by remember {
		mutableStateOf("")
	}
	var cutCycle by remember {
		mutableIntStateOf(dryCoconut.generalHarvestCycleInDays ?: 0)
	}
	var errorCutCycle by remember {
		mutableStateOf("")
	}
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.Start
	) {
		Text(
			text = "Basic Harvest Information",
			style = MaterialTheme.typography.headlineLarge,
			color = greyPrimary1
		)
		
		Column(
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalAlignment = Alignment.Start
		) {
			Text(
				text = "1 of 2 steps",
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary1
			)
			Row(
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.spacedBy(8.dp),
			) {
				Box(
					modifier = Modifier
						.clip(RoundedCornerShape(50f))
						.background(secondaryColor1)
						.height(8.dp)
						.weight(1f)
				)
				Box(
					modifier = Modifier
						.clip(RoundedCornerShape(50f))
						.background(greyTertiary2)
						.height(8.dp)
						.weight(1f)
				)
			}
		}
		
		CustomDropDown(
			modifier = Modifier
				.fillMaxWidth(),
			mandatoryField = true,
			label = "Crop Variety",
			menuList = DryCoconutOptions.varietyList,
			error = errorVariety,
			placeholder = "eg. Naati",
			onValueChange = {
				tcVariety = it
			},
		)
		
		RadioSelectContainer(
			label = "Crop Ready?",
			mandatoryField = true,
			options = harvestReadyOptions,
			selectedIndex = if (harvestReady >= 0) harvestReady else null,
			onOptionSelected = {
				harvestReady = it
			},
			error = errorHarvestReady
		)
		
		if (harvestReady == 1){
			CustomTextField(
				modifier = Modifier
					.fillMaxWidth(),
				value = numberOfTrees,
				onValueChange = {
					numberOfTrees = it
				},
				error = errorTrees,
				mandatoryField = true,
				label = "Number of Trees",
				placeholder = "Enter the total number of trees",
				keyboardOptions = KeyboardOptions.Default.copy(
					keyboardType = KeyboardType.Number
				),
			)
		}else {
			CustomTextField(
				modifier = Modifier
					.fillMaxWidth(),
				value = numberOfNuts,
				onValueChange = {
					numberOfNuts = it
				},
				error = errorNuts,
				mandatoryField = true,
				label = "Number of Nuts",
				placeholder = "Enter the number of nuts",
				keyboardOptions = KeyboardOptions.Default.copy(
					keyboardType = KeyboardType.Number
				),
			)
		}
		if (harvestReady == 1){
			Column(
				verticalArrangement = Arrangement.spacedBy(8.dp),
				horizontalAlignment = Alignment.Start
			) {
				Row (
					horizontalArrangement = Arrangement.spacedBy(4.dp),
				){
					Text(
						modifier = Modifier
							.wrapContentHeight()
							.padding(),
						text = "In How many days wil it be ready",
						style = MaterialTheme.typography.bodyMedium,
						color = greySecondary1
					)
					Text(
						modifier = Modifier
							.wrapContentHeight(),
						text = "*",
						style = MaterialTheme.typography.bodyMedium,
						color = dangerColor
					)
				}
				NumController(
					modifier = Modifier
						.fillMaxWidth(),
					value = readyInDays,
					onValueChange = {
						readyInDays = it
					},
				)
				if (errorDays.isNotEmpty()) {
					Text(
						modifier = Modifier
							.wrapContentHeight()
							.padding(),
						text = errorDays,
						style = MaterialTheme.typography.bodySmall,
						color = dangerColor
					)
				}
			}
		}
		
		Column(
			verticalArrangement = Arrangement.spacedBy(8.dp),
			horizontalAlignment = Alignment.Start
		) {
			Row (
				horizontalArrangement = Arrangement.spacedBy(4.dp),
			){
				Text(
					modifier = Modifier
						.wrapContentHeight()
						.padding(),
					text = "Cut Cycle in days",
					style = MaterialTheme.typography.bodyMedium,
					color = greySecondary1
				)
				Text(
					modifier = Modifier
						.wrapContentHeight(),
					text = "*",
					style = MaterialTheme.typography.bodyMedium,
					color = dangerColor
				)
			}
			NumController(
				modifier = Modifier
					.fillMaxWidth(),
				value = readyInDays,
				onValueChange = {
					readyInDays = it
				},
			)
		}
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Next",
			onClick = {
				errorVariety = if (tcVariety.isEmpty()) "Please select a variety" else ""
				errorTrees = if (numberOfTrees.isEmpty()) "Please enter the number of trees" else ""
				errorHarvestReady = if (harvestReady == -1) "Please select if it is ready" else ""
				errorDays = if (harvestReady == 1 && readyInDays == 0) "Please enter the number of days" else ""
				errorCutCycle = if (cutCycle == 0) "Please enter the cut cycle" else ""
				if (errorVariety.isEmpty() && errorHarvestReady.isEmpty() && errorTrees.isEmpty() && errorNuts.isEmpty() && errorDays.isEmpty() && errorCutCycle.isEmpty()){
					onNext(
						tcVariety,
						harvestReadyOptions[harvestReady] == "Yes",
						numberOfTrees.toInt(),
						numberOfNuts.toInt(),
						readyInDays,
						cutCycle
					)
				}
			}
		)
	}
}

@Preview(showBackground = true)
@Composable
private fun DryCoconutStep1QuestionsPreview(){
	DryCoconutStep1Questions(
		onNext = { a, b, c, d, e, f -> },
		dryCoconut = DryCoconut(
			cropId = "TODO()",
			generalHarvestCycleInDays = 25
		)
	)
}

@Composable
private fun DryCoconutStep2Questions(
	onSubmit: (Boolean, Int) -> Unit,
	onBack: () -> Unit,
	dryCoconut: DryCoconut
){
	var huskType by remember {
		mutableIntStateOf(
			if (dryCoconut.isWithHusk) 0
			else if (dryCoconut.isWithSemiHusk) 1
			else -1
		)
	}
	var errorHuskType by remember {
		mutableStateOf("")
	}
	var price by remember {
		mutableStateOf("")
	}
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.Start
	) {
		Text(
			text = "More Information, More Buyers !",
			style = MaterialTheme.typography.headlineLarge,
			color = greyPrimary1
		)
		
		Column(
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalAlignment = Alignment.Start
		) {
			Text(
				text = "2 of 2 steps",
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary1
			)
			Row(
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.spacedBy(8.dp),
			) {
				Box(
					modifier = Modifier
						.clip(RoundedCornerShape(50f))
						.background(secondaryColor1)
						.height(8.dp)
						.weight(1f)
				)
				Box(
					modifier = Modifier
						.clip(RoundedCornerShape(50f))
						.background(secondaryColor1)
						.height(8.dp)
						.weight(1f)
				)
			}
		}
		
		RadioSelectContainer(
			label = "Husk type",
			options = DryCoconutOptions.huskType,
			mandatoryField = true,
			selectedIndex = if (huskType >= 0) huskType else null,
			error = errorHuskType,
			onOptionSelected = {
				huskType = it
			},
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = price,
			onValueChange = {
				price = it
			},
			label = "Expected Price",
			placeholder = "eg. 35",
			trailing = "₹",
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		Row(
			horizontalArrangement = Arrangement.spacedBy(16.dp)
		) {
			CustomButton(
				text = "Back",
				onClick = {
					onBack()
				},
				buttonType = ButtonType.SECONDARY,
				modifier = Modifier
					.weight(1f)
			)
			
			CustomButton(
				text = "Submit",
				onClick = {
					errorHuskType = if (huskType == -1) "Please select an option" else ""
					if (errorHuskType.isEmpty()){
						onSubmit(
							huskType == 0,
							price.toInt()
						)
					}
				},
				modifier = Modifier
					.weight(1f)
			)
		}
	}
}