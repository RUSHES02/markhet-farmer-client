package enp.oneroot.farmerMarketplace.marketPrices.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary2
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2
import enp.oneroot.farmerMarketplace.ui.theme.infoColor
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor1

@Composable
fun MarketHolder(
	modifier: Modifier = Modifier,
) {
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(4.dp),
	){
		Row {
			Spacer(modifier = Modifier.weight(1f))
			
			Text(
				modifier = Modifier
					.background(infoColor)
					.clip(RoundedCornerShape(50f))
					.padding(4.dp),
				text = "Updated 2 days ago",
				color = greyPrimary3,
				style = MaterialTheme.typography.bodyLarge
			)
		}
		
		Row {
			Text(
				text = "Market Price",
				color = greyPrimary3,
				style = MaterialTheme.typography.labelMedium
			)
		}
	}
}

@Composable
private fun MarketPriceHolder(
	modifier: Modifier = Modifier,
){
	Row(
		modifier = modifier,
		horizontalArrangement = Arrangement.SpaceBetween
	) {
		Text(
			text = "Variety Name",
			color = greySecondary2,
			style = MaterialTheme.typography.labelMedium
		)
		
		Text(
			text = "Market Price",
			color = greyPrimary1,
			style = MaterialTheme.typography.labelMedium
		)
	}
}

@Preview
@Composable
private fun MarketHolderPreview(){
	MarketHolder()
}