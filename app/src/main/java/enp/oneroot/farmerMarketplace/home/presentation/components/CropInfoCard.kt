package enp.oneroot.farmerMarketplace.home.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.crops.domain.modal.Banana
import enp.oneroot.farmerMarketplace.crops.domain.modal.DryCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.crops.domain.modal.TenderCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Turmeric
import enp.oneroot.farmerMarketplace.crops.domain.modal.toCropInfoUi
import enp.oneroot.farmerMarketplace.home.domain.modal.CropProfileStatus
import enp.oneroot.farmerMarketplace.home.presentation.questions.QuestionsDialog
import enp.oneroot.farmerMarketplace.ui.theme.colorTransparent
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalMaterialApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CropInfoCard(
	modifier: Modifier = Modifier,
	superCrop: SuperCrop,
	updateCrop: (SuperCrop) -> Unit
) {
	val mixPanel: MixpanelAPI = koinInject()
	val TAG = "CropInfoCard"
	val cropInfoUi = superCrop.toCropInfoUi()
	Log.d(TAG, "Crop Type: ${cropInfoUi.cropProfileStatus}")
	
	var questionDialog by remember {
		mutableStateOf(false)
	}
	if (questionDialog){
		QuestionsDialog(
			onDismiss = {
				questionDialog = false
			},
			superCrop = superCrop,
			updateCrop = {crop ->
				updateCrop(crop)
				Log.d(TAG, "updateCrop: $crop")
			}
		)
	}
	
	Column(
		modifier = modifier
			.wrapContentHeight()
			.clip(RoundedCornerShape(40f))
			.background(surfaceColor)
			.padding(16.dp),
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Text(
			modifier = Modifier,
			text = stringResource(R.string.complete_details),
			style = MaterialTheme.typography.titleSmall,
			color = greyPrimary3
		)
		
		Column(
			modifier = Modifier
				.width(IntrinsicSize.Min),
			verticalArrangement = Arrangement.spacedBy(8.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			CropCompletionBar(
				modifier = Modifier
					.clickable{
						if (cropInfoUi.cropProfileStatus == CropProfileStatus.FILL_FORM){
							questionDialog = true
						}
					},
				bookingStatus = cropInfoUi.cropProfileStatus
			)
			
			if (cropInfoUi.cropProfileStatus == CropProfileStatus.FILL_FORM){
				CustomButton(
					text = stringResource(R.string.fill_farm),
					onClick = {
						questionDialog = true
					},
					modifier = Modifier
						.fillMaxWidth(),
				)
			}
		}
		
		RTHButton(
			modifier = Modifier
				.fillMaxWidth(),
			initialConfirmationState = if (cropInfoUi.readyToHarvest) ConfirmationState.CONFIRMED else ConfirmationState.DEFAULT,
			onConfirmed = {rth ->
				when (superCrop){
					is Banana -> {
						updateCrop(superCrop.copy(isReadyToHarvest = rth))
						mixPanel.track("BananaQuestions", JSONObject().apply {
							put("rth", rth)
						})
					}
					is DryCoconut -> {
						updateCrop(superCrop.copy(isReadyToHarvest = rth))
						mixPanel.track("DCQuestions", JSONObject().apply {
							put("rth", rth)
						})
					}
					is TenderCoconut -> {
						updateCrop(superCrop.copy(isReadyToHarvest = rth))
						mixPanel.track("TCQuestions", JSONObject().apply {
							put("rth", rth)
						})
					}
					is Turmeric -> {
						updateCrop(superCrop.copy(isReadyToHarvest = rth))
						mixPanel.track("TurmericQuestions", JSONObject().apply {
							put("rth", rth)
						})
					}
				}
				
			}
		)
		
		if (cropInfoUi.nextHarvestDate.isNotBlank() && cropInfoUi.generalHarvestCycle != null) {
			val harvestProgress = (cropInfoUi.generalHarvestCycle - cropInfoUi.daysLeftToHarvest) / cropInfoUi.generalHarvestCycle.toFloat()
			var sliderPosition by remember { mutableFloatStateOf((harvestProgress)) }
			val interactionSource: MutableInteractionSource =
				remember { MutableInteractionSource() }
			
			Column {
				Slider(
					modifier = Modifier
						.fillMaxWidth()
						.height(40.dp),
					enabled = false,
					value = sliderPosition,
					onValueChange = { sliderPosition = it },
					colors = SliderDefaults.colors(
						thumbColor = colorTransparent,
						activeTrackColor = secondaryColor1,
						inactiveTrackColor = secondaryColor2
					),
					interactionSource = interactionSource,
					thumb = {
						Box(
							modifier = Modifier
								.size(15.dp)
								.background(
									secondaryColor1,
									shape = CircleShape
								),
							contentAlignment = Alignment.Center
						) {}
					},
					track = {
						Box(
							modifier = Modifier
								.fillMaxWidth()
								.height(5.dp)
								.background(secondaryColor2, shape = RoundedCornerShape(50f))
						) {
							Box(
								modifier = Modifier
									.fillMaxWidth(fraction = it.value)
									.height(5.dp)
									.background(secondaryColor1, shape = RoundedCornerShape(50f))
							)
						}
					}
				)
				
				Text(
					text = stringResource(R.string.farm_ready_in, cropInfoUi.daysLeftToHarvest),
					style = MaterialTheme.typography.bodyLarge,
					color = greySecondary2
				)
			}
		}
	}
}

@Preview
@Composable
private fun CropInfoCardPreview() {
	CropInfoCard(
		superCrop = TenderCoconut(
			cropId = "TODO()",
			generalHarvestCycleInDays = 35
		),
		updateCrop = {  },
	)
}