package com.example.markhetfarmerclient.home.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.core.presentation.components.BuyerOverview
import com.example.markhetfarmerclient.core.presentation.modal.BuyerOverviewUI
import com.example.markhetfarmerclient.ui.theme.primaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.domain.CropTypes

@Composable
fun PriceHolder(
	modifier: Modifier = Modifier,
	buyerOverviewUI: BuyerOverviewUI,
	onCall: (String, CropTypes, String) -> Unit
) {
	Log.d("PriceHolder", "PriceHolder: $buyerOverviewUI")
	Row (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		horizontalArrangement = Arrangement.spacedBy(8.dp),
		verticalAlignment = Alignment.CenterVertically
	) {
		BuyerOverview(
			modifier = Modifier
				.weight(1f),
			buyerOverviewUi = buyerOverviewUI
		)
		
		IconButton(
			modifier = Modifier
				.clip(CircleShape)
				.background(secondaryColor2Trans1),
			onClick = {
				onCall(
					buyerOverviewUI.buyerId,
					buyerOverviewUI.cropTypes,
					buyerOverviewUI.cropId!!
				)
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

@Preview
@Composable
private fun PriceHolderPreview() {
	PriceHolder(
		buyerOverviewUI = BuyerOverviewUI(
			name = "TODO()",
			isBuyerVerified = true,
			price = "Rs 26.5",
			lastUpdated = "TODO()",
			taluk = "TODO()",
			buyerId = "TODO()",
			priceId = "TODO()",
			mobileNumber = "TODO()",
			cropTypes = CropTypes.TENDER_COCONUT
		),
		onCall = {a, b, c -> }
	)
}