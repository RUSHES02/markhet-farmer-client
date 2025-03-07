package enp.oneroot.farmerMarketplace.bookings.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.bookings.presentation.modals.BookingUi
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary4
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.bookings.domain.modal.BookingStatus
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.ButtonType
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun BookingsHolder(
	modifier: Modifier = Modifier,
	bookingUi : BookingUi,
	updateReservation: (String, BookingStatus) -> Unit,
	createCall: (String, CropTypes, String) -> Unit,
) {
	var acceptBookingDialog by remember {
		mutableStateOf(false)
	}
	val mixPanel: MixpanelAPI = koinInject()
	
	if (acceptBookingDialog){
		ConfirmationDialogue(
			heading = stringResource(R.string.accept_booking),
			message = stringResource(R.string.booking_cnf),
			confirmTag = "Accept",
			onDismiss = { acceptBookingDialog = false },
			onConfirm = {
				updateReservation(bookingUi.reservationId, BookingStatus.BOOKED)
			}
		)
	}
	
	var rejectBookingDialog by remember {
		mutableStateOf(false)
	}
	if (rejectBookingDialog){
		ConfirmationDialogue(
			heading = stringResource(R.string.reject_booking),
			message = stringResource(R.string.booking_reject_cnf),
			confirmTag = "Reject",
			onDismiss = { rejectBookingDialog = false },
			onConfirm = {
				updateReservation(bookingUi.reservationId, BookingStatus.REJECTED)
			}
		)
	}
	
	var cancelBookingDialog by remember {
		mutableStateOf(false)
	}
	if (cancelBookingDialog){
		ConfirmationDialogue(
			heading = stringResource(R.string.cancel_booking),
			message = stringResource(R.string.booking_cancel_cnf),
			confirmTag = "Cancel",
			onDismiss = { cancelBookingDialog = false },
			onConfirm = {
				updateReservation(bookingUi.reservationId, BookingStatus.CANCELLED)
			}
		)
	}
	
	Column(
		modifier = modifier,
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
				text = "Booking ID: ${bookingUi.reservationId.slice(0..5)}",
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
						onClick = {
							if (bookingUi.buyer.cropType != null && bookingUi.buyer.cropId != null){
								createCall(
									bookingUi.buyer.buyerId,
									bookingUi.buyer.cropType,
									bookingUi.buyer.cropId
								)
							}
						}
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
							text = stringResource(R.string.reject),
							onClick = {
								rejectBookingDialog = true
								mixPanel.track("Reservation", JSONObject().apply {
									put("action", "Rejected")
									put("crop", bookingUi.buyer.cropType)
								})
							},
							buttonType = ButtonType.SECONDARY,
							color = dangerColor,
							modifier = Modifier
								.weight(1f)
						)
						
						CustomButton(
							text = stringResource(R.string.accept),
							onClick = {
								acceptBookingDialog = true
								mixPanel.track("Reservation", JSONObject().apply {
									put("action", "Confirmed")
									put("crop", bookingUi.buyer.cropType)
								})
							},
							modifier = Modifier
								.weight(1f)
						)
					}
					
					BookingStatus.BOOKED -> {
						CustomButton(
							text = stringResource(R.string.cancel),
							onClick = {
								cancelBookingDialog = true
								mixPanel.track("Reservation", JSONObject().apply {
									put("action", "Cancel")
									put("crop", bookingUi.buyer.cropType)
								})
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
			reservationDate = "TODO()",
			status = BookingStatus.BOOKED,
			updatedAt = "TODO()",
			buyer = BuyerOverviewUI(
				name = "Abhijaan",
				isBuyerVerified = true,
				subHeading = listOf("taluk", "variety"),
				lastUpdated = "TODO()",
				buyerId = "TODO()",
				cropType = CropTypes.TENDER_COCONUT
			)
		),
		updateReservation = { a, b -> },
		createCall = { a,b,c  -> },
	)
}