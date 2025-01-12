package com.example.markhetfarmerclient.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.bookings.presentation.modals.BookingUi
import com.example.markhetfarmerclient.ui.theme.greySecondary4
import com.example.markhetfarmerclient.ui.theme.primaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.bookings.domain.modal.BookingStatus
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.ButtonType
import com.example.markhetfarmerclient.core.presentation.components.CustomButton
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI
import com.example.markhetfarmerclient.crops.domain.BananaOptions
import com.example.markhetfarmerclient.ui.theme.dangerColor

@Composable
fun BookingsHolder(
	modifier: Modifier = Modifier,
	bookingUi : BookingUi,
	onClick: (String) -> Unit
) {
	Column(
		modifier = modifier
			.clickable {
				onClick(bookingUi.reservationId)
			},
		verticalArrangement = Arrangement.spacedBy(8.dp)
	) {
		Row(
			modifier = Modifier
				.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			StatusTag(status = bookingUi.status)
			
			Text(
				text = "Booking ID: ${bookingUi.reservationId}",
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary4
			)
		}
		
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min)
				.clip(RoundedCornerShape(20f))
				.background(primaryColor1)
				.padding(
					vertical = 16.dp,
					horizontal = 8.dp
				),
			verticalArrangement = Arrangement.spacedBy(4.dp)
		) {
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				verticalAlignment = Alignment.CenterVertically
			) {
				BookingsOverview(
					modifier = Modifier
						.weight(1f),
					bookingUi = bookingUi
				)
				
				Column(
					modifier = Modifier,
					verticalArrangement = Arrangement.Center,
					horizontalAlignment = Alignment.End
				) {
					IconButton(
						modifier = Modifier
							.clip(CircleShape)
							.background(secondaryColor2Trans1),
						onClick = { }
					) {
						Icon(
							imageVector = ImageVector.vectorResource(id = R.drawable.ic_call),
							contentDescription = "Call",
							tint = secondaryColor1
						)
					}
				}
			}
			Row(
				modifier = Modifier,
				horizontalArrangement = Arrangement.spacedBy(16.dp),
				verticalAlignment = Alignment.Bottom
			) {
				when (bookingUi.status) {
					BookingStatus.INITIATED -> {}
					BookingStatus.PENDING -> {
						CustomButton(
							text = "Reject",
							onClick = {
							
							},
							buttonType = ButtonType.SECONDARY,
							color = dangerColor,
							modifier = Modifier
								.weight(1f)
						)
						
						CustomButton(
							text = "Accept",
							onClick = {
							
							},
							modifier = Modifier
								.weight(1f)
						)
					}
					
					BookingStatus.BOOKED -> {
						CustomButton(
							text = "Cancel",
							onClick = {
							
							},
							buttonType = ButtonType.SECONDARY,
							color = dangerColor,
							modifier = Modifier
								.fillMaxWidth()
						)
					}
					
					BookingStatus.REJECTED -> {}
					BookingStatus.COMPLETED -> {}
					BookingStatus.CANCELLED -> {}
				}
			}
		}
	}
}

@Preview
@Composable
private fun BookingHolderPreview() {
	BookingsHolder(
		bookingUi = BookingUi(
			createdAt = "TODO()",
			reservationId = "TODO()",
			price = "@ 26.23",
			reservationDate = "TODO()",
			status = BookingStatus.BOOKED,
			updatedAt = "TODO()",
			buyer = BuyerOverviewUI(
				name = "Abhijaan",
				isBuyerVerified = true,
				price = "23/nut",
				lastUpdated = "TODO()",
				taluk = "TODO()",
				buyerId = "TODO()",
				priceId = "TODO()",
				mobileNumber = "TODO()",
				cropTypes = CropTypes.TENDER_COCONUT
			)
		),
		onClick = {  }
	)
}