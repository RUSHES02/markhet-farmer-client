package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.bookings.domain.modal.CropProfileStatus
import com.example.markhetfarmerclient.bookings.presentation.modals.BookingStatusUi
import com.example.markhetfarmerclient.bookings.presentation.modals.StatusList
import com.example.markhetfarmerclient.ui.theme.colorTransparent
import com.example.markhetfarmerclient.ui.theme.greyPrimary2
import com.example.markhetfarmerclient.ui.theme.greyPrimary3
import com.example.markhetfarmerclient.ui.theme.greySecondary3
import com.example.markhetfarmerclient.ui.theme.greyTertiary1
import com.example.markhetfarmerclient.ui.theme.greyTertiary2
import com.example.markhetfarmerclient.ui.theme.primaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor1

@Composable
fun CropCompletionBar(
	modifier: Modifier = Modifier,
	bookingStatus: CropProfileStatus
) {
	var found = false
	Row(
		modifier = modifier
	) {
		StatusList.forEachIndexed { index, progress ->
			if (found){
				StatusTab(status = progress.copy(barType = StatusBarType.INCOMPLETE))
			}else {
				if (progress.status == bookingStatus) {
					StatusTab(status = progress.copy(barType = StatusBarType.CURRENT))
					found = true
				}
			}
			if (!found) {
				StatusTab(status = progress.copy(barType = StatusBarType.COMPLETED))
			}
		}
	}
}

@Preview(showBackground = true)
@Composable
private fun BookingStatusBarPreview() {
	CropCompletionBar(
		bookingStatus = CropProfileStatus.GET_BUYERS
	)
}

@Composable
private fun StatusTab(status: BookingStatusUi){
	Row (
		verticalAlignment = Alignment.Top,
		horizontalArrangement = Arrangement.spacedBy(2.dp)
	) {
		if (status.status != CropProfileStatus.RTH) {
			StatusLine(type = status.barType)
		}
		Column (
			verticalArrangement = Arrangement.spacedBy(8.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			StatusStop(
				type = status.barType,
				icon = status.icon
			)
			
			Column(
				horizontalAlignment = Alignment.CenterHorizontally,
			) {
				Text(
					text = status.heading,
					style = MaterialTheme.typography.bodySmall,
					color = greyPrimary2
				)
				Text(
					text = status.subheading,
					style = MaterialTheme.typography.labelMedium,
					color = greyPrimary3
				)
			}
		}
	}
}

@Composable
private fun StatusLine(type: StatusBarType){
	Box(
		modifier = Modifier
			.height(40.dp),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = ImageVector.vectorResource(R.drawable.status_line),
			contentDescription = "",
			tint = if (type != StatusBarType.INCOMPLETE) secondaryColor1
			else greyTertiary1
		)
	}
}

@Composable
private fun StatusStop(
	icon: Int,
	type: StatusBarType,
){
	Box(
		modifier = Modifier
			.size(40.dp)
			.border(
				width = 1.dp,
				shape = CircleShape,
				color = if (type != StatusBarType.INCOMPLETE) secondaryColor1
				else colorTransparent
			)
			.padding(3.dp)
			.background(
				if (type != StatusBarType.INCOMPLETE) secondaryColor1
				else greyTertiary2,
				shape = CircleShape
			)
			.padding(4.dp),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = if (type == StatusBarType.COMPLETED) ImageVector.vectorResource(R.drawable.ic_correct)
			else ImageVector.vectorResource(icon),
			contentDescription = "",
			tint = if (type != StatusBarType.INCOMPLETE) primaryColor1
			else greySecondary3
		)
	}
}

enum class StatusBarType {
	COMPLETED,
	INCOMPLETE,
	CURRENT,
}