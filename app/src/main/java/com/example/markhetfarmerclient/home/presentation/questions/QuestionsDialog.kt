package com.example.markhetfarmerclient.home.presentation.questions

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun QuestionsDialog(
	onDismiss:() -> Unit,
	superCrop: SuperCrop,
	updateCrop: (SuperCrop) -> Unit
) {
	val TAG = "QuestionsDialog"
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
			
			when (superCrop){
				is Banana -> {
					BananaQuestionContainer(
						banana = superCrop,
						updateCrop = {crop ->
							updateCrop(crop)
							Log.d(TAG, "updateCrop: $crop")
						}
					)
				}
				
				is Turmeric -> {
					TurmericQuestionContainer(
						turmeric = superCrop,
						updateCrop = {crop ->
							updateCrop(crop)
						}
					)
				}
				
				is DryCoconut -> {
					DryCoconutQuestionContainer(
						dryCoconut = superCrop,
						updateCrop = {crop ->
							updateCrop(crop)
						}
					)
				}
				
				is TenderCoconut -> {
					TenderCoconutQuestionContainer(
						tenderCoconut = superCrop,
						updateCrop = {crop ->
							updateCrop(crop)
						}
					)
				}
			}
		}
	}
}