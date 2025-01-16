package com.example.markhetfarmerclient.home.presentation.questions

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.core.presentation.components.ButtonType
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.core.presentation.components.CustomDropDown
import com.example.markhetfarmerclient.core.presentation.components.CustomTextField
import com.example.markhetfarmerclient.crops.domain.TurmericOptions
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric
import com.example.markhetfarmerclient.home.presentation.components.RadioSelectContainer
import com.example.markhetfarmerclient.ui.theme.colorTransparent
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary1
import com.example.markhetfarmerclient.ui.theme.greyTertiary2
import com.example.markhetfarmerclient.ui.theme.primaryColor3
import com.example.markhetfarmerclient.ui.theme.secondaryColor1

@Composable
fun TurmericQuestionContainer(
	turmeric: Turmeric,
	updateCrop: (SuperCrop) -> Unit
){
	var turmericObject by remember {
		mutableStateOf(turmeric)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	
	Box(
	
	){
		if (slide == 1){
			TurmericStep1Questions(
				onNext = { variety, polishType, turmericType ->
					turmericObject.copy(
						variety = variety,
						polishType = polishType,
						turmericType = turmericType
					)
					slide = 2
				},
				turmeric = turmericObject
			)
		}else if (slide == 2){
			Turmeric2Questions(
				onSubmit = { finger, bulb, total ->
					turmericObject.copy(
						fingerQuantity = if (finger == 0) null else finger.toDouble(),
						bulbQuantity = if (bulb == 0) null else bulb.toDouble(),
						totalQuantity = if (total == 0) null else total.toDouble(),
					)
					updateCrop(turmeric)
				},
				onBack = {
					slide = 1
				},
				turmeric = turmericObject
			)
		}
	}
}

@Composable
private fun TurmericStep1Questions(
	onNext: (String, String, String) -> Unit,
	turmeric: Turmeric,
){
	
	val TAG = "TCStep1Questions"
	var turmericVariety by remember {
		mutableStateOf(if(turmeric.variety == null) "" else turmeric.variety)
	}
	var errorVariety by remember {
		mutableStateOf("")
	}
	var polishType by remember {
		mutableIntStateOf(
			if (!turmeric.polishType.isNullOrBlank())
				TurmericOptions.polishTypeList.indexOf(turmeric.polishType).takeIf { it != -1 } ?: -1
			else
				-1
		)
	}
	var errorPolishType by remember {
		mutableStateOf("")
	}
	var turmericType by remember {
		mutableStateOf(
			if (!turmeric.turmericType.isNullOrBlank())
				TurmericOptions.turmericTypeList.indexOf(turmeric.turmericType).takeIf { it != -1 } ?: -1
			 else
				-1
		)
	}
	var errorTurmericType by remember {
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
			menuList = TurmericOptions.varietyList,
			error = errorVariety,
			value = turmericVariety,
			placeholder = "eg. Naati",
			onValueChange = {
				turmericVariety = it
			},
		)
		
		RadioSelectContainer(
			label = "Polished Type",
			options = TurmericOptions.polishTypeList,
			mandatoryField = true,
			selectedIndex = if (polishType >= 0) polishType else null,
			error = errorPolishType,
			onOptionSelected = {
				polishType = it
			},
		)
		
		RadioSelectContainer(
			label = "Type",
			options = TurmericOptions.turmericTypeList,
			mandatoryField = true,
			selectedIndex = if (turmericType >= 0) turmericType else null,
			error = errorTurmericType,
			onOptionSelected = {
				turmericType = it
			},
		)
		
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = "Next",
			onClick = {
				errorVariety = if (turmericVariety.isEmpty()) "Please select a variety" else ""
				errorPolishType = if (polishType == -1) "Please select a polishing type" else ""
				errorTurmericType = if (turmericType == -1) "Please select a turmeric type" else ""
				if (errorVariety.isEmpty() && errorPolishType.isEmpty() && errorTurmericType.isEmpty()){
					onNext(
						turmericVariety,
						TurmericOptions.polishTypeList[polishType],
						TurmericOptions.turmericTypeList[turmericType],
					)
				}
			}
		)
	}
}

@Composable
private fun Turmeric2Questions(
	onSubmit: (Int, Int, Int) -> Unit,
	onBack: () -> Unit,
	turmeric: Turmeric,
){
	val TAG = "TCStep2Questions"
	val units = listOf("kg", "quintal", "ton")
	var selectedUnit by remember {
		mutableIntStateOf(0)
	}
	var fingerCount by remember {
		mutableIntStateOf(turmeric.fingerQuantity?.toInt() ?: 0)
	}
	var bulbCount by remember {
		mutableIntStateOf(turmeric.bulbQuantity?.toInt() ?: 0)
	}
	var totalQuantity by remember {
		mutableStateOf(fingerCount + bulbCount)
	}
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.Start
	){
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
		
		UnitSelector(
			modifier = Modifier,
			units = units,
			selectedUnit = selectedUnit,
			onUnitSelected = { selectedUnit = it }
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = if (fingerCount == 0) "" else fingerCount.toString(),
			onValueChange = {
				fingerCount = it.toIntOrNull() ?: 0
			},
			label = "Finger Quantity",
			placeholder = "eg. 400",
			trailing = units[selectedUnit],
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = if (bulbCount == 0) "" else bulbCount.toString(),
			onValueChange = {
				bulbCount = it.toIntOrNull() ?: 0
			},
			label = "bulb Quantity",
			placeholder = "eg. 400",
			trailing = units[selectedUnit],
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = if (totalQuantity == 0) "" else totalQuantity.toString(),
			onValueChange = {
				totalQuantity = it.toIntOrNull() ?: 0
			},
			label = "Total Quantity",
			placeholder = "eg. 400",
			trailing = units[selectedUnit],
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
						fingerCount,
						bulbCount,
						totalQuantity
					)
				},
				modifier = Modifier
					.weight(1f)
			)
		}
	}
}

@Composable
private fun UnitSelector(
	modifier: Modifier = Modifier,
	units: List<String>,
	selectedUnit: Int,
	onUnitSelected: (Int) -> Unit,
){
	
	Row(
		modifier = modifier
			.background(colorTransparent)
			.clip(RoundedCornerShape(20f))
			.border(
				width = 1.dp,
				color = secondaryColor1,
				shape = RoundedCornerShape(20f)
			)
	){
		units.forEachIndexed { i, unit ->
			Text(
				modifier = Modifier
					.weight(1f)
					.background(
						if (i == selectedUnit) secondaryColor1
						else colorTransparent
					)
					.border(
						shape = RectangleShape,
						color = secondaryColor1,
						width = 1.dp
					)
					.clickable {
						onUnitSelected(i)
					}
					.padding(vertical = 12.dp),
				textAlign = TextAlign.Center,
				text = unit,
				style = MaterialTheme.typography.titleLarge,
				color = if (i == selectedUnit) primaryColor3 else secondaryColor1,
			)
		}
	}
}

@Preview(
	widthDp = 500,
	showBackground = true)
@Composable
private fun UnitSelectorPreview(){
	UnitSelector(
		modifier = Modifier
			.width(100.dp),
		onUnitSelected = {
			
		},
		units = listOf("kg", "quintal", "ton"),
		selectedUnit = 0,
	)
}
