package com.example.markhetfarmerclient.bookings.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.presentation.components.Tag
import com.example.markhetfarmerclient.ui.theme.greySecondary2
import com.example.markhetfarmerclient.bookings.presentation.modals.BookingUi
import com.example.markhetfarmerclient.core.presentation.components.BuyerOverview
import kotlin.let

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BookingsOverview(
	modifier: Modifier = Modifier,
	bookingUi : BookingUi
) {
	
	Column(
		modifier = modifier,
		verticalArrangement = Arrangement.spacedBy(8.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			verticalAlignment = Alignment.CenterVertically,
			horizontalArrangement = Arrangement.spacedBy(4.dp)
		) {
			Text(
				text = stringResource(R.string.booking_for),
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary2
			)
			
			Row(
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				Tag(
					text = bookingUi.reservationDate
				)
			}
		}
		
		bookingUi.buyer.let { buyer ->
			BuyerOverview(
				modifier =  Modifier
					.weight(1f),
				buyerOverviewUi = buyer
			)
		}
		
	}
}

@Preview
@Composable
private fun BookingsHolderPreview() {
	BookingsOverview(
		modifier = TODO(),
		bookingUi = TODO()
	)
}