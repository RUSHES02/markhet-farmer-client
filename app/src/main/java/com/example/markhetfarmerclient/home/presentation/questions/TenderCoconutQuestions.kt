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
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.TenderCocOptions
import com.example.markhetfarmerclient.home.presentation.components.RadioSelectContainer
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary1
import com.example.markhetfarmerclient.ui.theme.greyTertiary2
import com.example.markhetfarmerclient.ui.theme.secondaryColor1

@Composable
fun TenderCoconutQuestionContainer(
	tenderCoconut: TenderCoconut,
	updateCrop: (SuperCrop) -> Unit
){
	var tenderCoconutObject by remember {
		mutableStateOf(tenderCoconut)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	
	Box(
	
	){
		if (slide == 1){
			TenderCoconutStep1Questions(
				onNext = { variety, trees, ready, days, cutCycle ->
					tenderCoconutObject = tenderCoconutObject.copy(
						variety = variety,
						numberOfTrees = trees,
						nextHarvestDate = DateCalculator.addDaysToToday(days.toLong()),
						generalHarvestCycleInDays = if (cutCycle == 0) null else cutCycle
					)
					slide = 2
				},
				tenderCoconut = tenderCoconutObject
			)
		}else if (slide == 2){
			TenderCoconutStep2Questions(
				onSubmit = { height, nuts, spots, price ->
					tenderCoconutObject = tenderCoconutObject.copy(
						heightOfTree = height,
						nutsFromLastHarvest = nuts,
					)
					updateCrop(tenderCoconutObject)
				},
				onBack = {
					slide = 1
				},
				tenderCoconut = tenderCoconut
			)
		}
	}
}

@Composable
private fun TenderCoconutStep1Questions(
	onNext: (String, Int, Boolean, Int, Int) -> Unit,
	tenderCoconut: TenderCoconut,
){
	
	val TAG = "TCStep1Questions"
	var tcVariety by remember {
		mutableStateOf("")
	}
	var errorVariety by remember {
		mutableStateOf("")
	}
	var numberOfTrees by remember {
		mutableStateOf(if(tenderCoconut.numberOfTrees == null) "" else tenderCoconut.numberOfTrees.toString())
	}
	var errorTrees by remember {
		mutableStateOf("")
	}
	val harvestReadyOptions = listOf(
		"Yes", "No"
	)
	var harvestReady by remember {
		mutableStateOf("No")
	}
	var errorHarvestReady by remember {
		mutableStateOf("")
	}
	var readyInDays by remember {
		mutableIntStateOf(0)
	}
	var errorDays by remember {
		mutableStateOf("")
	}
	var cutCycle by remember {
		mutableIntStateOf(tenderCoconut.generalHarvestCycleInDays ?: 0)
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
			label = "Select Tender Coconut Variety",
			menuList = TenderCocOptions.varietyList,
			error = errorVariety,
			placeholder = "Dry Coconut Variety",
			onValueChange = {
				tcVariety = it
			},
		)
		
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
		
		RadioSelectContainer(
			label = "Is the harvest ready now?",
			mandatoryField = true,
			options = harvestReadyOptions,
			onOptionSelected = {
				harvestReady = harvestReadyOptions[it]
			},
			error = errorHarvestReady
		)
		
		if (harvestReady == "No"){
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
				errorHarvestReady = if (harvestReady.isEmpty()) "Please select an option" else ""
				errorDays = if (harvestReady == "No" && readyInDays == 0) "Please enter the number of days" else ""
				errorCutCycle = if (cutCycle == 0) "Please enter the cut cycle" else ""
				if (errorVariety.isEmpty() && errorTrees.isEmpty() && errorHarvestReady.isEmpty() && errorDays.isEmpty() && errorCutCycle.isEmpty()){
					onNext(
						tcVariety,
						numberOfTrees.toInt(),
						harvestReady == "Yes",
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
private fun TenderCoconutStep1QuestionsPreview(){
	TenderCoconutStep1Questions(
		onNext = { a, b, c, d, e -> },
		tenderCoconut = TenderCoconut(
			cropId = "TODO()",
			generalHarvestCycleInDays = 35
		)
	)
}

@Composable
private fun TenderCoconutStep2Questions(
	onSubmit: (Int, Int, Boolean, Int) -> Unit,
	onBack: () -> Unit,
	tenderCoconut: TenderCoconut
){
	var height by remember {
		mutableStateOf(if(tenderCoconut.heightOfTree == null) "" else tenderCoconut.heightOfTree.toString() )
	}
	var numberOfNuts by remember {
		mutableStateOf(if(tenderCoconut.nutsFromLastHarvest == null) "" else tenderCoconut.nutsFromLastHarvest.toString())
	}
	var errorNuts by remember {
		mutableStateOf("")
	}
	val hasSpotsList = listOf(
		"Yes", "No"
	)
	var hasSpots by remember {
		mutableStateOf("")
	}
	var errorHasSpots by remember {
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
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = height,
			onValueChange = {
				height = it
			},
			label = "Height of trees",
			placeholder = "Enter the height of the tress",
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = numberOfNuts,
			onValueChange = {
				numberOfNuts = it
			},
			mandatoryField = true,
			error = errorNuts,
			label = "Nuts from Last Harvest",
			placeholder = "Enter the number of nuts",
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		RadioSelectContainer(
			label = "Has Spots?",
			options = hasSpotsList,
			mandatoryField = true,
			error = errorHasSpots,
			onOptionSelected = {
				hasSpots = hasSpotsList[it]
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
			placeholder = "Enter the price per unit",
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
					errorNuts = if (numberOfNuts.isEmpty()) "Please enter the number of nuts" else ""
					errorHasSpots = if (hasSpots.isEmpty()) "Please select an option" else ""
					if (errorNuts.isEmpty() && errorHasSpots.isEmpty()){
						onSubmit(
							height.toInt(),
							numberOfNuts.toInt(),
							hasSpots == "Yes",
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