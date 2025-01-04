package com.example.markhetfarmerclient.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.bookings.domain.modal.CropProfileStatus
import com.example.markhetfarmerclient.ui.theme.bookedColor
import com.example.markhetfarmerclient.ui.theme.cancelledColor
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyPrimary3
import com.example.markhetfarmerclient.ui.theme.pendingColor
import com.example.markhetfarmerclient.ui.theme.primaryColor3
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans1

@Composable
fun StatusTag(status: CropProfileStatus) {
	
	Box(
		modifier = Modifier
			.clip(RoundedCornerShape(50f))
			.padding(
				horizontal = 8.dp,
				vertical = 4.dp
			),
		contentAlignment = Alignment.Center,
	){
		Text(
			text = getStatusTag(status),
			style = MaterialTheme.typography.labelMedium,
		)
	}
}

fun getStatusTag(status: CropProfileStatus): String {
	return when(status){
		CropProfileStatus.RTH -> TODO()
		CropProfileStatus.FILL_FORM -> TODO()
		CropProfileStatus.GET_BUYERS -> TODO()
	}
}

@Preview(backgroundColor = 0xffffffff)
@Composable
private fun StatusTagPreview() {
	StatusTag(
		status = CropProfileStatus.RTH
	)
}