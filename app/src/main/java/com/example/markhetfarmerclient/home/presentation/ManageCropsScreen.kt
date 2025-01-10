package com.example.markhetfarmerclient.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.CircularCropTile
import com.example.markhetfarmerclient.core.presentation.components.CustomAppBar
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyPrimary3
import com.example.markhetfarmerclient.ui.theme.primaryColor1
import com.example.markhetfarmerclient.ui.theme.surfaceColor
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import com.example.markhetfarmerclient.home.presentation.components.AddCropsDialog

@Composable
fun ManageCropsScreen(
	savedCropList: List<Crop> = emptyList<Crop>(),
	onDelete: (String) -> Unit,
	addCrops: (List<CropTypes>) -> Unit,
	navController: NavController
) {
	val addedCropTypes = savedCropList.map { it.cropType }
	val cropsNotAdded = CropTypes.entries.filterNot { it in addedCropTypes }
	
	var addCropsDialog by remember {
		mutableStateOf(false)
	}
	if (addCropsDialog){
		AddCropsDialog(
			cropList = cropsNotAdded,
			onDismiss = {
				addCropsDialog = false
			},
			onSubmit = { newCrops ->
				addCrops(newCrops)
			}
		)
	}
	
	Scaffold(
		topBar = {
			CustomAppBar(
				title = "Your Crops",
				onBackClick = {
					navController.popBackStack()
				},
			)
		}
	){innerPadding ->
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
			savedCropList.forEach { crop ->
				CropItem(
					modifier = Modifier
						.fillMaxWidth(),
					crop = crop,
					onDelete = { cropId ->
						onDelete(cropId)
					}
				)
			}
			
			if (savedCropList.size < 4) {
				CustomButton(
					modifier = Modifier
						.fillMaxWidth(),
					text = "Add Another Crop",
					onClick = {
						addCropsDialog = true
					}
				)
			}
		}
	}
}

@Composable
private fun CropItem(
	crop: Crop,
	onDelete: (String) -> Unit,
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
				onDelete(crop.cropId!!)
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