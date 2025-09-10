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
import enp.oneroot.farmerMarketplace.crops.domain.modal.Banana
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.crops.domain.BananaOptions
import enp.oneroot.farmerMarketplace.home.presentation.components.RadioSelectContainer
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary2
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun BananaQuestionContainer(
	banana: Banana,
	updateCrop: (SuperCrop) -> Unit
){
	
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	val context = LocalContext.current
	var bananaObject by remember {
		mutableStateOf(banana)
	}
	var slide by remember {
		mutableIntStateOf(1)
	}
	LaunchedEffect(Unit) {
		mixPanel.track("BananaQuestions", JSONObject().apply {
			put("stage", "Step1")
		})
		cleverTap.pushEvent("BananaQuestions", mapOf(
			"Identity" to "FARMER",
			"stage" to "Step1",
			"Variety" to bananaObject.variety,
			"Trees" to bananaObject.numberOfTrees,
			"RTH" to bananaObject.isReadyToHarvest,
			"CropId" to bananaObject.cropId,
			"CropName" to "Banana"
		))
	}
	Box(
	
	){
		if (slide == 1){
			BananaStep1Questions(
				onNext = { variety, trees, ready, days ->
					bananaObject = bananaObject.copy(
						variety = variety,
						numberOfTrees = if(trees == 0) null else trees,
						quantity = if(trees == 0) null else trees.toFloat(),
						nextHarvestDate = DateCalculator.addDaysToToday(days.toLong())
					)
					slide = 2
					mixPanel.track("BananaQuestions", JSONObject().apply {
						put("stage", "Step2")
					})
					cleverTap.pushEvent("BananaQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Step2",
						"Variety" to bananaObject.variety,
						"Trees" to bananaObject.numberOfTrees,
						"RTH" to bananaObject.isReadyToHarvest,
						"CropId" to bananaObject.cropId,
						"CropName" to "Banana"
					))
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
					mixPanel.track("BananaQuestions", JSONObject().apply {
						put("stage", "Submit")
					})
					cleverTap.pushEvent("BananaQuestions", mapOf(
						"Identity" to "FARMER",
						"Stage" to "Submit",
						"Variety" to bananaObject.variety,
						"Trees" to bananaObject.numberOfTrees,
						"RTH" to bananaObject.isReadyToHarvest,
						"CropId" to bananaObject.cropId,
						"CropName" to "Banana"
					))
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
	val context = LocalContext.current
	val TAG = "BananaStep1Questions"
	Log.d(TAG, "Banana: $banana")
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
			menuList = BananaOptions.varietyList,
			error = errorVariety,
			value = bananaVariety,
			placeholder = stringResource(R.string.variety_ph),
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
		CustomButton(
			modifier = Modifier
				.fillMaxWidth(),
			text = stringResource(R.string.next),
			onClick = {
				errorVariety = if (bananaVariety.isEmpty()) context.getString(R.string.variety_error) else ""
				errorTrees = if (numberOfTrees.isEmpty()) context.getString(R.string.notress_error) else ""
				errorHarvestReady = if (harvestReady == -1) context.getString(R.string.opt_error) else ""
				errorDays = if (harvestReady == 1 && readyInDays == 0) context.getString(R.string.no_days_error) else ""
				if (errorVariety.isEmpty() && errorTrees.isEmpty() && errorHarvestReady.isEmpty() && errorDays.isEmpty()){
					Log.d(TAG, "BananaStep1Questions: Next")
					onNext(
						bananaVariety,
						if (numberOfTrees.isEmpty()) 0 else numberOfTrees.toInt(),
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
		
		CustomDropDown(
			modifier = Modifier
				.fillMaxWidth(),
			label = stringResource(R.string.which_cut),
			menuList = BananaOptions.cutCount,
			placeholder = "eg. 4",
			onValueChange = {
				cutCycle = it.toInt()
			},
		)
		
		RadioSelectContainer(
			label = stringResource(R.string.cut_type),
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
			label = stringResource(R.string.exp_price_label),
			placeholder = stringResource(R.string.price_ph),
			leadingText = "₹",
			trailingText = "kg",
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