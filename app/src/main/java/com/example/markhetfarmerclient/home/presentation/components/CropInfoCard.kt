package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.ui.theme.greyPrimary3
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun CropInfoCard(
	modifier: Modifier = Modifier,
) {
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
			modifier = Modifier
				.fillMaxWidth(),
			text = "Complete the details, find more buyers !",
			style = MaterialTheme.typography.titleSmall,
			color = greyPrimary3
		)
		
	}
}