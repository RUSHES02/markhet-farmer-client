package enp.oneroot.farmerMarketplace.notification.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.CircularCropTile
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI
import enp.oneroot.farmerMarketplace.ui.theme.colorTransparent
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.presentation.components.ButtonType
import enp.oneroot.farmerMarketplace.home.presentation.components.PriceHolder
import enp.oneroot.farmerMarketplace.home.presentation.modals.PriceUi
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor3
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1

@Composable
fun BuyerNotification(
	onDismiss: () -> Unit,
	onCall: (String, CropTypes) -> Unit,
	buyerOverviewUI: BuyerOverviewUI,
	cropType: CropTypes
) {
	Dialog(
		onDismissRequest = { onDismiss() }
	) {
		Box(
			modifier = Modifier
		){
			Column(
				modifier = Modifier
					.padding(
						top = 38.dp,
						bottom = 50.dp
					)
					.fillMaxWidth()
					.clip(RoundedCornerShape(20f))
					.background(primaryColor3)
					.background(secondaryColor2Trans2)
					.padding(16.dp),
				verticalArrangement = Arrangement.spacedBy(12.dp)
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
				
				Text(
					modifier = Modifier
						.fillMaxWidth(),
					text = stringResource(R.string.recom_buyer_label),
					style = MaterialTheme.typography.titleLarge,
					color = secondaryColor1,
					textAlign = TextAlign.Center
				)
				PriceHolder(
					modifier = Modifier
						.fillMaxWidth(),
					buyerOverviewUi = buyerOverviewUI,
					expandable = false,
					cropType = cropType
				)
				
				Spacer(modifier = Modifier.size(10.dp))
			}
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.clip(RoundedCornerShape(20f))
					.background(colorTransparent)
					.align(Alignment.TopStart),
				horizontalArrangement = Arrangement.SpaceEvenly
			) {
				CircularCropTile(
					modifier = Modifier,
					color = primaryColor3,
					cropType = buyerOverviewUI.cropType,
				)
			}
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.clip(RoundedCornerShape(20f))
					.background(colorTransparent)
					.align(Alignment.BottomEnd),
				horizontalArrangement = Arrangement.SpaceEvenly
			){
				ActionButton(
					color = dangerColor,
					buttonType = ButtonType.SECONDARY,
					icon = R.drawable.ic_cancel,
					label = stringResource(R.string.ignore),
					onClick = {
						onDismiss()
					}
				)
				ActionButton(
					icon = R.drawable.ic_outline_call,
					label = stringResource(R.string.call),
					onClick = {
						if (buyerOverviewUI.cropType != null) {
							onCall(
								buyerOverviewUI.buyerId,
								buyerOverviewUI.cropType
							)
						}
					}
				)
			}
		}
	}
}

@Preview(showBackground = true)
@Composable
private fun BuyerNotificationPreview(){
	BuyerNotification(
		onDismiss = {  },
		onCall = { a, b -> },
		buyerOverviewUI = BuyerOverviewUI(
			name = "Abhijaan",
			isBuyerVerified = true,
			subHeading = listOf("taluk"),
			lastUpdated = "Updated 2 days ago",
			buyerId = "TODO()",
			cropType = CropTypes.TENDER_COCONUT,
			dailyPrices = listOf(
				PriceUi(
					price = "₹ 100/kg",
					priceId = "TODO()",
					variety = "Nendra"
				),
				PriceUi(
					price = "₹ 100/kg",
					priceId = "TODO()",
					variety = "G9"
				),
			)
		),
		cropType = CropTypes.TENDER_COCONUT
	)
}