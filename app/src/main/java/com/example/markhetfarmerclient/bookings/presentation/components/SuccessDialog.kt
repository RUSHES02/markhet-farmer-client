package com.example.markhetfarmerclient.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.markhetfarmerclient.ui.theme.greyPrimary3
import com.example.markhetfarmerclient.ui.theme.surfaceColor
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.presentation.components.ButtonType
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.ui.theme.secondaryColor1

@Composable
fun SuccessDialog(
	successTag: String,
	onDismiss: () -> Unit,
	onFarmClick: () -> Unit
) {
	Dialog(
		onDismissRequest = {
			onDismiss()
		}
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
			verticalArrangement = Arrangement.spacedBy(10.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			Row {
				Spacer(modifier = Modifier.weight(1f))
				
				Icon(
					modifier = Modifier
						.clickable{
							onDismiss()
						},
					imageVector = Icons.Default.Close,
					contentDescription = "Close",
					tint = greyPrimary3
				)
			}
			
			Icon(
				modifier = Modifier
					.size(50.dp),
				imageVector = ImageVector.vectorResource(R.drawable.ic_confirm),
				contentDescription = "Success",
				tint = secondaryColor1
			)
			Text(
				text = stringResource(R.string.booking) + successTag,
				style = MaterialTheme.typography.bodyMedium,
				textAlign = TextAlign.Center,
				color = greyPrimary3
			)
			
			CustomButton(
				text = stringResource(R.string.problem_call_us),
				icon = R.drawable.ic_customer_sup,
				modifier = Modifier
					.fillMaxWidth(),
				onClick = {  },
			)
			
			CustomButton(
				text = stringResource(R.string.continue_searching_farms),
				modifier = Modifier
					.fillMaxWidth(),
				onClick = {
					onFarmClick()
				},
				buttonType = ButtonType.SECONDARY
			)
		}
	}
}