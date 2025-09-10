package enp.oneroot.farmerMarketplace.home.presentation.questions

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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.presentation.components.ButtonType
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomDropDown
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomTextField
import enp.oneroot.farmerMarketplace.core.presentation.components.NumController
import enp.oneroot.farmerMarketplace.core.presentation.utils.DateCalculator
import enp.oneroot.farmerMarketplace.crops.domain.modal.DryCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.crops.domain.DryCoconutOptions
import enp.oneroot.farmerMarketplace.home.presentation.components.RadioSelectContainer
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary2
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun DryCoconutQuestionContainer(
	dryCoconut: DryCoconut,
	updateCrop: (SuperCrop) -> Unit
){
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	var dryCoconutObject by remember {
		mutableStateOf(dryCoconut)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	
	LaunchedEffect(Unit) {
		mixPanel.track("DCQuestions", JSONObject().apply {
			put("stage", "Step1")
		})
		cleverTap.pushEvent("DCQuestions", mapOf(
			"Identity" to "FARMER",
			"Stage" to "Step1",
			"Variety" to dryCoconutObject.variety,
			"Trees" to dryCoconutObject.numberOfTrees,
			"RTH" to dryCoconutObject.isReadyToHarvest,
			"CropId" to dryCoconutObject.cropId,
			"CropName" to "Dry Coconut"
		))
	}
	Box(
	
	){
		if (slide == 1){
			DryCoconutStep1Questions(
				onNext = { variety, ready, trees, nuts, days, cutCycle ->
					Log.d("DCQues", "$variety || $ready || $trees || $nuts || $days || $cutCycle")
					dryCoconutObject = dryCoconutObject.copy(
						variety = variety,
						numberOfTrees = if (trees == 0) null else trees,
						nextHarvestDate = DateCalculator.addDaysToToday(days.toLong()),
						quantity = if (ready) nuts.toFloat() else trees.toFloat(),
						numberOfNutsAvailable = nuts,
						generalHarvestCycleInDays = if (cutCycle == 0) null else cutCycle,
						isHarvested = ready
					)
					slide = 2
					mixPanel.track("DCQuestions", JSONObject().apply {
						put("stage", "Step2")
					})
					cleverTap.pushEvent("DCQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Step2",
						"Variety" to dryCoconutObject.variety,
						"Trees" to dryCoconutObject.numberOfTrees,
						"RTH" to dryCoconutObject.isReadyToHarvest,
						"CropId" to dryCoconutObject.cropId,
						"CropName" to "Dry Coconut"
					))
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
					updateCrop(dryCoconutObject)
					mixPanel.track("DCQuestions", JSONObject().apply {
						put("stage", "Submit")
					})
					cleverTap.pushEvent("DCQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Submit",
						"Variety" to dryCoconutObject.variety,
						"Trees" to dryCoconutObject.numberOfTrees,
						"RTH" to dryCoconutObject.isReadyToHarvest,
						"CropId" to dryCoconutObject.cropId,
						"CropName" to "Dry Coconut"
					))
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
	val context = LocalContext.current
	val TAG = "DCStep1Questions"
	var dcVariety by remember {
		mutableStateOf(if(dryCoconut.variety == null) "" else dryCoconut.variety)
	}
	var errorVariety by remember {
		mutableStateOf("")
	}
	val harvestReadyOptions = listOf(
		stringResource(R.string.yes), stringResource(R.string.no)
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
			label = stringResource(R.string.variety_label),
			menuList = DryCoconutOptions.varietyList,
			error = errorVariety,
			value = dcVariety,
			placeholder = stringResource(R.string.variety_ph),
			onValueChange = {
				dcVariety = it
			},
		)
		
		RadioSelectContainer(
			label = stringResource(R.string.crop_ready_label),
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
				label = stringResource(R.string.n0_of_trees),
				placeholder = stringResource(R.string.notrees_ph),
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
				label = stringResource(R.string.no_of_nuts_label),
				placeholder = stringResource(R.string.nuts_ph),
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
						text = stringResource(R.string.ready_days_label),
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
					text = stringResource(R.string.cut_cycle_label),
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
				value = cutCycle,
				onValueChange = {
					cutCycle = it
				},
			)
		}
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = stringResource(R.string.next),
			onClick = {
				errorVariety = if (dcVariety.isEmpty()) context.getString(R.string.variety_error) else ""
				errorTrees = if (harvestReady == 1 && numberOfTrees.isEmpty()) context.getString(R.string.notress_error) else ""
				errorHarvestReady = if (harvestReady == -1) context.getString(R.string.opt_error) else ""
				errorDays = if (harvestReady == 1 && readyInDays == 0) context.getString(R.string.no_days_error) else ""
				errorCutCycle = if (cutCycle == 0) context.getString(R.string.cut_cycle_error) else ""
				errorNuts = if (harvestReady == 0 && numberOfNuts.isEmpty()) context.getString(R.string.error_nuts) else ""
				if (
					errorVariety.isEmpty() &&
					errorTrees.isEmpty() &&
					errorHarvestReady.isEmpty() &&
					errorDays.isEmpty() &&
					errorCutCycle.isEmpty() &&
					errorNuts.isEmpty()
				){
					onNext(
						dcVariety,
						harvestReadyOptions[harvestReady] == "Yes",
						if (numberOfTrees.isEmpty()) 0 else numberOfTrees.toInt(),
						if (numberOfNuts.isEmpty()) 0  else numberOfNuts.toInt(),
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
	val context = LocalContext.current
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
		verticalArrangement = Arrangement.spacedBy(12.dp),
		horizontalAlignment = Alignment.Start
	) {
		Text(
			text = stringResource(R.string.ques2_header),
			style = MaterialTheme.typography.headlineLarge,
			color = greyPrimary1
		)
		
		Column(
			verticalArrangement = Arrangement.spacedBy(4.dp),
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
		
		RadioSelectContainer(
			label = stringResource(R.string.husk_type_label),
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
			label = stringResource(R.string.exp_price_label),
			placeholder = stringResource(R.string.price_ph),
			leadingText = "₹",
			trailingText = "nuts",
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
					errorHuskType = if (huskType == -1) context.getString(R.string.husk_error) else ""
					if (errorHuskType.isEmpty()){
						onSubmit(
							huskType == 0,
							if (price.isEmpty()) 0 else price.toInt()
						)
					}
				},
				modifier = Modifier
					.weight(1f)
			)
		}
	}
}