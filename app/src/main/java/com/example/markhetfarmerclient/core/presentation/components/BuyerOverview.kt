package com.example.markhetfarmerclient.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowOverflow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI
import com.example.markhetfarmerclient.ui.theme.greyDark
import com.example.markhetfarmerclient.ui.theme.greyPrimary3
import com.example.markhetfarmerclient.ui.theme.greySecondary2
import com.example.markhetfarmerclient.ui.theme.greySecondary3

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BuyerOverview(
	modifier: Modifier = Modifier,
	buyerOverviewUi: BuyerOverviewUI,
) {
	Column (
		modifier = modifier,
		verticalArrangement = Arrangement.spacedBy(4.dp),
	){
		
		FlowRow  (
			modifier = Modifier
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(4.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp),
			overflow = FlowRowOverflow.Clip
		) {
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				Text(
					text = buyerOverviewUi.name,
					style = MaterialTheme.typography.titleMedium,
					color = greySecondary2
				)
				if (buyerOverviewUi.isBuyerVerified) {
					Icon(
						imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
						contentDescription = "Verified Farmer",
						tint = greySecondary2
					)
				}
				if (buyerOverviewUi.taluk.isNotEmpty()) {
					VerticalDivider(
						thickness = 2.dp,
						color = greyPrimary3,
					)
				}
			}
			
			Row(
				modifier = Modifier
					.fillMaxHeight(),
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(4.dp)
			) {
				Text(
					text = buyerOverviewUi.taluk,
					style = MaterialTheme.typography.titleMedium,
					color = greySecondary2
				)
			}
		}
		
		Row(
			modifier = Modifier
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(4.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			Text(
				text = buyerOverviewUi.price,
				style = MaterialTheme.typography.labelLarge,
				color = greyPrimary3
			)
			
			Box(
				modifier = Modifier
					.padding(horizontal = 2.dp)
					.size(3.dp)
					.background(color = greyDark, shape = CircleShape)
			)
			
			Text(
				text = buyerOverviewUi.lastUpdated,
				style = MaterialTheme.typography.labelSmall,
				color = greySecondary3
			)
		}
	}
}

@Preview
@Composable
private fun BuyerOverviewPreview() {
	BuyerOverview(
		buyerOverviewUi = BuyerOverviewUI(
			name = "Abhijaan",
			isBuyerVerified = true,
			price = "Rs. 26/nuts",
			lastUpdated = "Updated 2 days ago",
			taluk = "Allahabad",
			buyerId = "TODO()",
			priceId = "TODO()",
			mobileNumber = "TODO()",
			cropTypes = CropTypes.TENDER_COCONUT
		)
	)
}

