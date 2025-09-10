package enp.oneroot.farmerMarketplace.home.presentation.questions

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
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.crops.domain.modal.TenderCoconut
import enp.oneroot.farmerMarketplace.crops.domain.TenderCocOptions
import enp.oneroot.farmerMarketplace.home.presentation.components.RadioSelectContainer
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary2
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun TenderCoconutQuestionContainer(
	tenderCoconut: TenderCoconut,
	updateCrop: (SuperCrop) -> Unit
){
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	
	var tenderCoconutObject by remember {
		mutableStateOf(tenderCoconut)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	LaunchedEffect(Unit) {
		mixPanel.track("TCQuestions", JSONObject().apply {
			put("stage", "Step1")
		})
		cleverTap.pushEvent("TCQuestions", mapOf(
			"Identity" to "FARMER",
			"Stage" to "Step1",
			"Variety" to tenderCoconutObject.variety,
			"Trees" to tenderCoconutObject.numberOfTrees,
			"RTH" to tenderCoconutObject.isReadyToHarvest,
			"CropId" to tenderCoconutObject.cropId
		))
	}
	Box(
	
	){
		if (slide == 1){
			TenderCoconutStep1Questions(
				onNext = { variety, trees, ready, days, cutCycle ->
					tenderCoconutObject = tenderCoconutObject.copy(
						variety = variety,
						quantity = if (trees == 0) null else trees.toFloat(),
						numberOfTrees = if (trees == 0) null else trees,
						nextHarvestDate = DateCalculator.addDaysToToday(days.toLong()),
						generalHarvestCycleInDays = if (cutCycle == 0) null else cutCycle
					)
					slide = 2
					mixPanel.track("TCQuestions", JSONObject().apply {
						put("stage", "Step2")
					})
					cleverTap.pushEvent("TCQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Step2",
						"Variety" to tenderCoconutObject.variety,
						"Trees" to tenderCoconutObject.numberOfTrees,
						"RTH" to tenderCoconutObject.isReadyToHarvest,
						"CropId" to tenderCoconutObject.cropId
					))
				},
				tenderCoconut = tenderCoconutObject
			)
		}else if (slide == 2){
			TenderCoconutStep2Questions(
				onSubmit = { height, nuts, spots, price ->
					tenderCoconutObject = tenderCoconutObject.copy(
						heightOfTree = if (height == 0) null else height,
						nutsFromLastHarvest = if (nuts == 0) null else nuts,
						price = if (price == 0) null else price,
						hasSpots = spots
					)
					updateCrop(tenderCoconutObject)
					mixPanel.track("TCQuestions", JSONObject().apply {
						put("stage", "Submit")
					})
					cleverTap.pushEvent("TCQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Submit",
						"Variety" to tenderCoconutObject.variety,
						"Trees" to tenderCoconutObject.numberOfTrees,
						"RTH" to tenderCoconutObject.isReadyToHarvest,
						"CropId" to tenderCoconutObject.cropId
					))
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
	val context = LocalContext.current
	val TAG = "TCStep1Questions"
	var tcVariety by remember {
		mutableStateOf(if(tenderCoconut.variety == null) "" else tenderCoconut.variety)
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
		stringResource(R.string.yes), stringResource(R.string.no)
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
	var cutCycle by remember {
		mutableIntStateOf(tenderCoconut.generalHarvestCycleInDays ?: 0)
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
			menuList = TenderCocOptions.varietyList,
			error = errorVariety,
			value = tcVariety,
			placeholder = stringResource(R.string.variety_ph),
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
			label = stringResource(R.string.n0_of_trees),
			placeholder = stringResource(R.string.notrees_ph),
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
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
//						Log.d(TAG, "NextHar: ${DateCalculator.addDaysToToday(it.toLong())}")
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
			if (errorCutCycle.isNotEmpty()) {
				Text(
					modifier = Modifier
						.wrapContentHeight()
						.padding(),
					text = errorCutCycle,
					style = MaterialTheme.typography.bodySmall,
					color = dangerColor
				)
			}
		}
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = stringResource(R.string.next),
			onClick = {
				errorVariety = if (tcVariety.isEmpty()) context.getString(R.string.variety_error) else ""
				errorTrees = if (numberOfTrees.isEmpty()) context.getString(R.string.notress_error) else ""
				errorHarvestReady = if (harvestReady == -1) context.getString(R.string.opt_error) else ""
				errorDays = if (harvestReady == 1 && readyInDays == 0) context.getString(R.string.no_days_error) else ""
				errorCutCycle = if (cutCycle == 0) context.getString(R.string.cut_cycle_error) else ""
				if (errorVariety.isEmpty() && errorTrees.isEmpty() && errorHarvestReady.isEmpty() && errorDays.isEmpty() && errorCutCycle.isEmpty()){
					onNext(
						tcVariety,
						if (numberOfTrees.isEmpty()) 0 else numberOfTrees.toInt(),
						harvestReadyOptions[harvestReady] == "Yes",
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
            generalHarvestCycleInDays = 35,
        )
	)
}

@Composable
private fun TenderCoconutStep2Questions(
	onSubmit: (Int, Int, Boolean, Int) -> Unit,
	onBack: () -> Unit,
	tenderCoconut: TenderCoconut
){
	val context = LocalContext.current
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
		stringResource(R.string.yes), stringResource(R.string.no)
	)
	var hasSpots by remember {
		mutableIntStateOf(-1)
	}
	var errorHasSpots by remember {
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
		
		CustomTextField(
			modifier = Modifier
				.fillMaxWidth(),
			value = height,
			onValueChange = {
				height = it
			},
			label = stringResource(R.string.tree_height_label),
			placeholder = stringResource(R.string.tree_height_ph),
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
			label = stringResource(R.string.last_har_nuts_label),
			placeholder = stringResource(R.string.nuts_ph),
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
		)
		
		RadioSelectContainer(
			label = stringResource(R.string.spots_label),
			options = hasSpotsList,
			mandatoryField = true,
			error = errorHasSpots,
			selectedIndex = if (hasSpots >= 0) hasSpots else null,
			onOptionSelected = {
				hasSpots = it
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
					errorNuts = if (numberOfNuts.isEmpty()) context.getString(R.string.error_nuts) else ""
					errorHasSpots = if (hasSpots == -1) context.getString(R.string.error_spots) else ""
					if (errorNuts.isEmpty() && errorHasSpots.isEmpty()){
						onSubmit(
							if (height.isEmpty()) 0 else height.toInt(),
							if (numberOfNuts.isEmpty()) 0 else numberOfNuts.toInt(),
							hasSpotsList[hasSpots] == "Yes",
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