package com.example.markhetfarmerclient.home.presentation.questions

import android.util.Log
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
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.BananaOptions
import com.example.markhetfarmerclient.home.presentation.components.RadioSelectContainer
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary1
import com.example.markhetfarmerclient.ui.theme.greyTertiary2
import com.example.markhetfarmerclient.ui.theme.secondaryColor1

@Composable
fun BananaQuestionContainer(
	banana: Banana,
	updateCrop: (SuperCrop) -> Unit
){
	var bananaObject by remember {
		mutableStateOf(banana)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	
	Box(
	
	){
		if (slide == 1){
			BananaStep1Questions(
				onNext = { variety, trees, ready, days ->
					bananaObject = bananaObject.copy(
						variety = variety,
						numberOfTrees = if(trees == 0) null else trees,
						nextHarvestDate = DateCalculator.addDaysToToday(days.toLong())
					)
					slide = 2
				},
				banana = bananaObject
			)
		}else if (slide == 2){
			BananaStep2Questions(
				onSubmit = { cutCount, cutType, price ->
					bananaObject = bananaObject.copy(
						cutCount = if (cutCount == 0) null else cutCount,
						cutType = if (cutType.isEmpty()) null else cutType,
						price = if (price == 0) null else price
					)
					updateCrop(bananaObject)
					Log.d("BananaQuestionContainer", "updateCrop: $bananaObject")
				},
				onBack = {
					slide = 1
				},
				banana = banana
			)
		}
	}
}

@Composable
private fun BananaStep1Questions(
	onNext: (String, Int, Boolean, Int) -> Unit,
	banana: Banana
){
	
	val TAG = "BananaStep1Questions"
	var bananaVariety by remember {
		mutableStateOf(if(banana.variety == null) "" else banana.variety)
	}
	var errorVariety by remember {
		mutableStateOf("")
	}
	var numberOfTrees by remember {
		mutableStateOf(if(banana.numberOfTrees == null) "" else banana.numberOfTrees.toString())
	}
	var errorTrees by remember {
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
	var readyInDays by remember {
		mutableIntStateOf(0)
	}
	var errorDays by remember {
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
			menuList = BananaOptions.varietyList,
			error = errorVariety,
			placeholder = "eg. Nendra",
			onValueChange = {
				bananaVariety = it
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
			placeholder = "\"eg. 400",
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		RadioSelectContainer(
			label = "Crop Ready?",
			mandatoryField = true,
			options = harvestReadyOptions,
			selectedIndex = if (harvestReady == -1) null else harvestReady,
			onOptionSelected = {
				harvestReady = it
			},
			error = errorHarvestReady
		)
		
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
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Next",
			onClick = {
				errorVariety = if (bananaVariety.isEmpty()) "Please select a variety" else ""
				errorTrees = if (numberOfTrees.isEmpty()) "Please enter the number of trees" else ""
				errorHarvestReady = if (harvestReady == -1) "Please select an option" else ""
				errorDays = if (harvestReady == 1 && readyInDays == 0) "Please enter the number of days" else ""
				if (errorVariety.isEmpty() && errorTrees.isEmpty() && errorHarvestReady.isEmpty() && errorDays.isEmpty()){
					Log.d(TAG, "BananaStep1Questions: Next")
					onNext(
						bananaVariety,
						numberOfTrees.toInt(),
						harvestReadyOptions[harvestReady] == "Yes",
						readyInDays
					)
				}
			}
		)
	}
}

@Preview(showBackground = true)
@Composable
private fun BananaStep1QuestionsPreview(){
	BananaStep1Questions(
		onNext = { a, b, c, d -> },
		banana = Banana(
			cropId = "TODO()",
			generalHarvestCycleInDays = 35
		)
	)
}

@Composable
private fun BananaStep2Questions(
	onSubmit: (Int, String, Int) -> Unit,
	onBack: () -> Unit,
	banana: Banana
){
	var cutCycle by remember {
		mutableIntStateOf(banana.cutCount ?: 0)
	}
	var cutType by remember {
		mutableIntStateOf(banana.cutType?.let { cutType ->
			BananaOptions.cutType.indexOf(cutType).takeIf { it != -1 }
		} ?: -1)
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
		
		CustomDropDown(
			modifier = Modifier
				.fillMaxWidth(),
			label = "Which Cut",
			menuList = BananaOptions.cutCount,
			placeholder = "eg. 4",
			onValueChange = {
				cutCycle = it.toInt()
			},
		)
		
		RadioSelectContainer(
			label = "Cut Type",
			options = BananaOptions.cutType,
			selectedIndex =  if (cutType == -1) null else cutType,
			onOptionSelected = {
				cutType = it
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
					onSubmit(
						cutCycle,
						if (cutType == -1) "" else
						BananaOptions.cutType[cutType],
						if (price.isEmpty()) 0 else price.toInt()
					)
				},
				modifier = Modifier
					.weight(1f)
			)
		}
	}
}