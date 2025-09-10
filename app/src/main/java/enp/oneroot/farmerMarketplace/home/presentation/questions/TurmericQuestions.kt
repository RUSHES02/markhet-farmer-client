package enp.oneroot.farmerMarketplace.home.presentation.questions

import android.util.Log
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.presentation.components.ButtonType
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomDropDown
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomTextField
import enp.oneroot.farmerMarketplace.crops.domain.TurmericOptions
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.crops.domain.modal.Turmeric
import enp.oneroot.farmerMarketplace.home.presentation.components.RadioSelectContainer
import enp.oneroot.farmerMarketplace.ui.theme.colorTransparent
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary2
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor3
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun TurmericQuestionContainer(
	turmeric: Turmeric,
	updateCrop: (SuperCrop) -> Unit
){
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	
	val TAG = "TurmericQues"
	var turmericObject by remember {
		mutableStateOf(turmeric)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	LaunchedEffect(turmericObject) {
		Log.d(TAG, "updatedCrop: ${turmericObject}")
	}
	LaunchedEffect(Unit) {
		mixPanel.track("TurmericQuestions", JSONObject().apply {
			put("stage", "Step1")
		})
		cleverTap.pushEvent("TurmericQuestions", mapOf(
			"Identity" to "FARMER",
			"Stage" to "Step1",
			"RTH" to turmericObject.isReadyToHarvest,
			"Variety" to turmericObject.variety,
			"Quantity" to turmericObject.totalQuantity,
			"CropId" to turmericObject.cropId,
			"CropName" to "Turmeric"
		))
	}
	Box(
	
	){
		if (slide == 1){
			TenderCoconutStep1Questions(
				onNext = { variety, polishType, turmericType, price ->
					Log.d(TAG, "ques1: $variety || $polishType || $turmericType")
					turmericObject = turmericObject.copy(
						variety = variety,
						polishType = polishType,
						turmericType = turmericType,
						price = if (price == 0) null else price,
					)
					slide = 2
					mixPanel.track("TurmericQuestions", JSONObject().apply {
						put("stage", "Step2")
					})
					cleverTap.pushEvent("TurmericQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Step2",
						"RTH" to turmericObject.isReadyToHarvest,
						"Variety" to turmericObject.variety,
						"CropId" to turmericObject.cropId,
						"Quantity" to turmericObject.totalQuantity,
						"CropName" to "Turmeric"
					))
				},
				turmeric = turmericObject
			)
		}else if (slide == 2){
			Turmeric2Questions(
				onSubmit = { finger, bulb, total ->
					Log.d(TAG, "ques2: $finger || $bulb || $total")
					turmericObject = turmericObject.copy(
						fingerQuantity = if (finger == 0.0f) null else finger,
						bulbQuantity = if (bulb == 0.0f) null else bulb,
						totalQuantity = if (total == 0.0f) null else total,
						quantity = if (total == 0.0f) null else total,
					)
					updateCrop(turmericObject)
					mixPanel.track("TurmericQuestions", JSONObject().apply {
						put("stage", "Submit")
					})
					cleverTap.pushEvent("TurmericQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Submit",
						"RTH" to turmericObject.isReadyToHarvest,
						"Variety" to turmericObject.variety,
						"Quantity" to turmericObject.totalQuantity,
						"CropId" to turmericObject.cropId,
						"CropName" to "Turmeric"
					))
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
private fun TenderCoconutStep1Questions(
	onNext: (String, String, String, Int) -> Unit,
	turmeric: Turmeric,
){
	val context = LocalContext.current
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
	var price by remember {
		mutableStateOf("")
	}
	Column(
		verticalArrangement = Arrangement.spacedBy(12.dp),
		horizontalAlignment = Alignment.Start
	) {
		Text(
			text = stringResource(R.string.basic_harvest_info),
			style = MaterialTheme.typography.headlineLarge,
			color = greyPrimary1
		)
		
		Column(
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalAlignment = Alignment.Start
		) {
			Text(
				text = stringResource(R.string.ques1_label),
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
			label = stringResource(R.string.region),
			menuList = TurmericOptions.varietyList,
			error = errorVariety,
			value = turmericVariety,
			placeholder = stringResource(R.string.eg_erode),
			onValueChange = {
				turmericVariety = it
			},
		)
		
		RadioSelectContainer(
			label = stringResource(R.string.polish_label),
			options = TurmericOptions.polishTypeList,
			mandatoryField = true,
			selectedIndex = if (polishType >= 0) polishType else null,
			error = errorPolishType,
			onOptionSelected = {
				polishType = it
			},
		)
		
		RadioSelectContainer(
			label = stringResource(R.string.tur_type_label),
			options = TurmericOptions.turmericTypeList,
			mandatoryField = true,
			selectedIndex = if (turmericType >= 0) turmericType else null,
			error = errorTurmericType,
			onOptionSelected = {
				turmericType = it
			},
		)

		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = price,
			onValueChange = {
				price = it
			},
			label = stringResource(R.string.exp_price_label),
			placeholder = stringResource(R.string.price_ph),
			leadingText = "₹",
			trailingText = "Quintal",
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)

		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = stringResource(R.string.next),
			onClick = {
				errorVariety = if (turmericVariety.isEmpty()) context.getString(R.string.variety_error) else ""
				errorPolishType = if (polishType == -1) context.getString(R.string.error_polish) else ""
				errorTurmericType = if (turmericType == -1) context.getString(R.string.error_tur_type) else ""
				if (errorVariety.isEmpty() && errorPolishType.isEmpty() && errorTurmericType.isEmpty()){
					onNext(
						turmericVariety,
						TurmericOptions.polishTypeList[polishType],
						TurmericOptions.turmericTypeList[turmericType],
						if (price.isEmpty()) 0 else price.toInt()
					)
				}
			}
		)
	}
}

@Composable
private fun Turmeric2Questions(
	onSubmit: (Float, Float, Float) -> Unit,
	onBack: () -> Unit,
	turmeric: Turmeric,
){
	
	val context = LocalContext.current
	val units = listOf("kg", "quintal", "ton")
	var selectedUnit by remember {
		mutableIntStateOf(selectUnit(turmeric.totalQuantity))
	}
	
	fun qtyEncoder(quantity: Int): Float {
		return when(selectedUnit) {
			0 -> quantity / 100.0f
			1 -> quantity.toFloat()
			else -> quantity * 10.0f
		}
	}
	
	fun qtyDecoder(quantity: Float?): Int {
		return if (quantity == null){
			0
		}else {
			when (selectedUnit) {
				0 -> (quantity * 100).toInt()
				1 -> quantity.toInt()
				else -> (quantity / 10).toInt()
			}
		}
	}
	
	var fingerCount by remember {
		mutableIntStateOf(qtyDecoder(turmeric.fingerQuantity))
	}
	var bulbCount by remember {
		mutableIntStateOf(qtyDecoder(turmeric.bulbQuantity))
	}
	var totalQuantity by remember {
		mutableIntStateOf(qtyDecoder(turmeric.totalQuantity))
	}
	LaunchedEffect(fingerCount, bulbCount) {
		totalQuantity = fingerCount + bulbCount
	}
	var errorQty by remember {
		mutableStateOf("")
	}
	
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.Start
	){
		Text(
			text = stringResource(R.string.ques2_header),
			style = MaterialTheme.typography.headlineLarge,
			color = greyPrimary1
		)
		
		Column(
			verticalArrangement = Arrangement.spacedBy(12.dp),
			horizontalAlignment = Alignment.Start
		) {
			Text(
				text = stringResource(R.string.ques2_label),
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
			label = stringResource(R.string.finger_quan_label),
			placeholder = stringResource(R.string.quant_ph),
			trailingText = units[selectedUnit],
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
			label = stringResource(R.string.bulb_quan_label),
			placeholder = stringResource(R.string.quant_ph),
			trailingText = units[selectedUnit],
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
			label = stringResource(R.string.total_qua_label),
			placeholder = stringResource(R.string.quant_ph),
			trailingText = units[selectedUnit],
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		Row(
			horizontalArrangement = Arrangement.spacedBy(16.dp)
		) {
			CustomButton(
				text = stringResource(R.string.back),
				onClick = {
					onBack()
				},
				buttonType = ButtonType.SECONDARY,
				modifier = Modifier
					.weight(1f)
			)
			
			CustomButton(
				text = stringResource(R.string.submit),
				onClick = {
					errorQty = if (totalQuantity == 0) context.getString(R.string.error_qty) else ""
					if (errorQty.isEmpty()) {
						onSubmit(
							qtyEncoder(fingerCount),
							qtyEncoder(bulbCount),
							qtyEncoder(totalQuantity)
						)
					}
				},
				modifier = Modifier
					.weight(1f)
			)
		}
	}
}


private fun selectUnit(quantity: Float?): Int {
	return when {
		quantity == null -> 1
		quantity < 0.0 -> 0
		quantity in 0.0..10.0 -> 1
		else -> 2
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
