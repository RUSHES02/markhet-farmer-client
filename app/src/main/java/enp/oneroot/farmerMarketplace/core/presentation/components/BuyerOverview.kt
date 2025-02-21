package enp.oneroot.farmerMarketplace.core.presentation.components

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BuyerOverview(
	modifier: Modifier = Modifier,
	buyerOverviewUi: BuyerOverviewUI,
	callButton: Boolean = true
) {

}

@Preview
@Composable
private fun BuyerOverviewPreview() {
	BuyerOverview(
		buyerOverviewUi = BuyerOverviewUI(
			name = "Abhijaan",
			isBuyerVerified = true,
			subHeading = listOf("Taluk", "Variety"),
			lastUpdated = "Updated 2 days ago",
			buyerId = "TODO()",
			cropType = CropTypes.TENDER_COCONUT
		)
	)
}


//		FlowRow  (
//			modifier = Modifier
//				.height(IntrinsicSize.Min),
//			horizontalArrangement = Arrangement.spacedBy(4.dp),
//			verticalArrangement = Arrangement.spacedBy(8.dp),
//			overflow = FlowRowOverflow.Clip
//		) {
//			Row(
//				modifier = Modifier
//					.height(IntrinsicSize.Min),
//				horizontalArrangement = Arrangement.spacedBy(4.dp),
//				verticalAlignment = Alignment.CenterVertically
//			) {
//				Text(
//					text = buyerOverviewUi.price,
//					style = MaterialTheme.typography.labelLarge,
//					color = greyPrimary3
//				)
//
//				if (buyerOverviewUi.subHeading.isNotEmpty()) {
//					VerticalDivider(
//						thickness = 2.dp,
//						color = greySecondary2,
//					)
//				}
//			}
//
//			buyerOverviewUi.subHeading.forEachIndexed { i, text ->
//				Row(
//					modifier = Modifier
//						.height(IntrinsicSize.Min),
//					verticalAlignment = Alignment.CenterVertically,
//					horizontalArrangement = Arrangement.spacedBy(4.dp)
//				) {
//					Text(
//						text = text!!,
//						style = MaterialTheme.typography.titleMedium,
//						color = greySecondary2
//					)
//					if (i != buyerOverviewUi.subHeading.lastIndex) {
//						VerticalDivider(
//							thickness = 2.dp,
//							color = greySecondary2,
//						)
//					}
//				}
//			}
//		}
