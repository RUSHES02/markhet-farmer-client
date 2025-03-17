package enp.oneroot.farmerMarketplace.crops.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.CircularCropTile
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomAppBar
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.authentication.presentation.components.CropTile
import enp.oneroot.farmerMarketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.farmerMarketplace.home.presentation.state.CropState
import org.json.JSONObject
import org.koin.compose.koinInject

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ManageCropsScreen(
	savedCropList: List<Crop> = emptyList<Crop>(),
	onDelete: (CropTypes, String) -> Unit,
	addCrop: (CropTypes) -> Unit,
	navController: NavController,
	createCropState: CropState,
	deleteCropState: CropState,
	extraCropList: List<String> = emptyList<String>()
) {
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	val addedCropTypes = savedCropList.map { it.cropType }
	val cropsNotAdded = CropTypes.entries.filterNot { it in addedCropTypes }
	var loadingIndicator by remember {
		mutableStateOf(false)
	}
	LaunchedEffect(Unit) {
		mixPanel.track("CropManagementPage")
		cleverTap.pushEvent("CropManagementPage")
	}
	LaunchedEffect(deleteCropState.loading) {
		loadingIndicator = deleteCropState.loading
	}
	LaunchedEffect(createCropState.loading) {
		loadingIndicator = createCropState.loading
	}
	Scaffold(
		topBar = {
			CustomAppBar(
				title = stringResource(R.string.your_crops),
				onBackClick = {
					navController.popBackStack()
				},
			)
		}
	){innerPadding ->
		Box {
			Column(
				modifier = Modifier
					.fillMaxSize()
					.background(surfaceColor)
					.padding(innerPadding)
					.padding(16.dp)
					.verticalScroll(rememberScrollState()),
				horizontalAlignment = Alignment.CenterHorizontally,
				verticalArrangement = Arrangement.spacedBy(16.dp)
			) {
				if (cropsNotAdded.isNotEmpty()) {
					Text(
						modifier = Modifier
							.fillMaxWidth(),
						text = stringResource(R.string.add_more_crops),
						style = MaterialTheme.typography.labelMedium,
						color = greyPrimary1
					)
					cropsNotAdded.forEach { crop ->
						AddCropItem(
							cropType = crop,
							onAdd = { newCrop ->
								addCrop(newCrop)
								mixPanel.track("CropAdded", JSONObject().apply {
									put("source", "CropManagement")
									put("crop", crop)
								})
								cleverTap.pushEvent("CropAdded", mapOf(
									"source" to "CropManagement",
									"crop" to crop
								))
							}
						)
					}
				}
				
				if (savedCropList.isNotEmpty()) {
					Text(
						modifier = Modifier
							.fillMaxWidth(),
						text = stringResource(R.string.crops_you_growing),
						style = MaterialTheme.typography.labelMedium,
						color = greyPrimary1
					)
					savedCropList.forEach { crop ->
						SavedCropItem(
							modifier = Modifier
								.fillMaxWidth(),
							crop = crop,
							onDelete = { cropType, cropId ->
								onDelete(cropType, cropId)
								mixPanel.track("CropDeleted", JSONObject().apply {
									put("crop", crop)
								})
								cleverTap.pushEvent("CropDeleted", mapOf(
									"crop" to crop
								))
							}
						)
					}
				}
				
				if (extraCropList.isNotEmpty()) {
					Text(
						modifier = Modifier
							.fillMaxWidth(),
						text = stringResource(R.string.crops_you_growing),
						style = MaterialTheme.typography.labelMedium,
						color = greyPrimary1
					)
					
					FlowRow(
						modifier = Modifier
							.fillMaxWidth(),
						horizontalArrangement = Arrangement.SpaceEvenly,
						verticalArrangement = Arrangement.spacedBy(20.dp)
					) {
						extraCropList.forEach { extraCrop ->
							CropTile(
								onClick = {},
								selected = false,
								name = extraCrop,
								other = true
							)
						}
					}
				}
			}
			
			LoadingOverlay(loadingIndicator)
		}
	}
}

@Composable
private fun SavedCropItem(
	crop: Crop,
	onDelete: (CropTypes, String) -> Unit,
	modifier: Modifier = Modifier
){
	Row (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		horizontalArrangement = Arrangement.spacedBy(8.dp),
		verticalAlignment = Alignment.CenterVertically
	){
		CircularCropTile(
			cropType = crop.cropType!!,
		)
		Text(
			text = getCropName(crop.cropType),
			modifier = Modifier.weight(1f),
			style = MaterialTheme.typography.labelMedium,
			color = greyPrimary3
		)
		
		IconButton(
			modifier = Modifier
				.clip(CircleShape)
				.background(dangerColor.copy(alpha = 0.2f)),
			onClick = {
				onDelete(crop.cropType, crop.cropId!!)
			}
		) {
			Icon(
				imageVector = ImageVector.vectorResource(id = R.drawable.ic_delete),
				contentDescription = "Call",
				tint = dangerColor
			)
		}
	}
}

@Composable
private fun AddCropItem(
	cropType: CropTypes,
	onAdd: (CropTypes) -> Unit,
	modifier: Modifier = Modifier
){
	Row (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		horizontalArrangement = Arrangement.spacedBy(8.dp),
		verticalAlignment = Alignment.CenterVertically
	){
		CircularCropTile(
			cropType = cropType,
		)
		Text(
			text = getCropName(cropType),
			modifier = Modifier.weight(1f),
			style = MaterialTheme.typography.labelMedium,
			color = greyPrimary3
		)
		
		IconButton(
			modifier = Modifier
				.clip(CircleShape)
				.background(secondaryColor2Trans1),
			onClick = {
				onAdd(cropType)
			}
		) {
			Icon(
				imageVector = ImageVector.vectorResource(id = R.drawable.ic_add),
				contentDescription = "Call",
				tint = secondaryColor1
			)
		}
	}
}