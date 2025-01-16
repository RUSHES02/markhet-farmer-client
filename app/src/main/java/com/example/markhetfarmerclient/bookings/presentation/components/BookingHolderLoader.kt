package com.example.markhetfarmerclient.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.core.presentation.components.ShimmerEffect
import com.example.markhetfarmerclient.ui.theme.primaryColor1

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookingHolderLoader(
	modifier: Modifier = Modifier
) {
	Column(
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(8.dp),
		horizontalAlignment = Alignment.Companion.CenterHorizontally
	) {
		// Placeholder for FlowRow (Text + Tags)
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.Companion.CenterVertically
		) {
			Box(
				modifier = Modifier
					.then(ShimmerEffect())
			)
			
			Box(
				modifier = Modifier
					.then(ShimmerEffect())
			)
		}
		FlowRow(
			modifier = Modifier
				.fillMaxWidth(),
			verticalArrangement = Arrangement.spacedBy(4.dp),
			horizontalArrangement = Arrangement.spacedBy(4.dp)
		) {
			// Placeholder for "Ready to Harvest on" text
			Box(
				modifier = Modifier.then(ShimmerEffect())
			)
			
			// Row for Tags
			Row(
				horizontalArrangement = Arrangement.spacedBy(10.dp)
			) {
				// Tag placeholder
				Box(
					modifier = Modifier
						.then(ShimmerEffect())
				)
				// Second Tag placeholder
				Box(
					modifier = Modifier
						.then(ShimmerEffect())
				)
			}
		}
		
		// Placeholder for CropOverview Row
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(16.dp),
		) {
			// Placeholder for CropOverview section
			Box(
				modifier = Modifier
					.then(ShimmerEffect())
			)
			
			// Placeholder for Call Icon
			Column(
				modifier = Modifier
					.fillMaxHeight(),
				verticalArrangement = Arrangement.Center,
				horizontalAlignment = Alignment.Companion.End
			) {
				Box(
					modifier = Modifier
						.then(ShimmerEffect())
				)
			}
		}
	}
}
