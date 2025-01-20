package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.markhetfarmerclient.authentication.presentation.components.CropTile
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.core.presentation.utils.CropHelper.Companion.getCropName
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddCropsDialog(
	cropList: List<CropTypes>,
	onDismiss: () -> Unit,
	onSubmit: (List<CropTypes>) -> Unit,
) {
	var selectedCrops = remember {
		mutableStateListOf<CropTypes>()
	}
	
	Dialog(
		onDismissRequest = {
			onDismiss()
		},
	) {
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.clip(RoundedCornerShape(40f))
				.background(surfaceColor)
				.padding(
					horizontal = 16.dp,
					vertical = 8.dp
				),
			horizontalAlignment = Alignment.CenterHorizontally,
			verticalArrangement = Arrangement.spacedBy(8.dp)
		) {
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.clickable{
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close"
				)
			}
			
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = "Add another crop",
				style = MaterialTheme.typography.headlineMedium,
				color = greyPrimary1,
				textAlign = TextAlign.Left
			)
			
			FlowRow (
				modifier = Modifier
					.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalArrangement = Arrangement.spacedBy(20.dp)
			){
				cropList.forEachIndexed { i, crop ->
					CropTile(
						onClick = { selected ->
							if (selected) selectedCrops.add(crop)
							else selectedCrops.remove(crop)
						},
						selected = selectedCrops.contains(crop),
						name = getCropName(crop),
					)
				}
			}
			
			CustomButton(
				modifier = Modifier
					.fillMaxWidth(),
				text = "Add Crop",
				onClick = {
					onSubmit(selectedCrops)
					onDismiss()
				},
			)
		}
	}
}