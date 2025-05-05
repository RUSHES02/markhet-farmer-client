package enp.oneroot.farmerMarketplace.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowOverflow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.ArrowDropUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.modal.BuyerOverviewUI
import enp.oneroot.farmerMarketplace.home.presentation.modals.PriceUi
import enp.oneroot.farmerMarketplace.ui.theme.colorText
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary2
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.pendingColor
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor2
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor3
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PriceHolder(
	modifier: Modifier = Modifier,
	buyerOverviewUi: BuyerOverviewUI,
	expandable: Boolean = true,
	expanded: Boolean = false,
	onExpand: (Boolean) -> Unit = {},
	onCall: ((String, CropTypes) -> Unit)? = null,
	onClick: () -> Unit = {}
) {
	
	var expandState by remember(expanded) {
		mutableStateOf(expanded)
	}
	if (!expandable) {
		expandState = true
	}
	Column (
		modifier = modifier
			.clip(RoundedCornerShape(20f))
			.background(primaryColor1)
			.clickable {
				onClick()
			}
			.padding(
				horizontal = 16.dp,
				vertical = 8.dp
			),
		verticalArrangement = Arrangement.spacedBy(4.dp),
	) {
		Row(
			modifier = Modifier
		) {
			Text(
				modifier = Modifier
					.fillMaxWidth(),
				text = buyerOverviewUi.lastUpdated,
				style = MaterialTheme.typography.labelSmall,
				color = greyPrimary3,
				textAlign = TextAlign.End
			)
		}
		
		Row (
			modifier = Modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min),
			horizontalArrangement = Arrangement.spacedBy(16.dp)
		) {
			Column(
				modifier = Modifier
					.weight(1f),
				verticalArrangement = Arrangement.spacedBy(4.dp)
			) {
				FlowRow(
					modifier = Modifier
						.height(IntrinsicSize.Min),
					horizontalArrangement = Arrangement.spacedBy(4.dp),
					verticalArrangement = Arrangement.spacedBy(8.dp),
					overflow = FlowRowOverflow.Clip
				) {
					Text(
						text = buyerOverviewUi.name,
						style = MaterialTheme.typography.titleMedium,
						color = greyPrimary3
					)
					
					if (buyerOverviewUi.isBuyerVerified) {
						Icon(
							imageVector = ImageVector.vectorResource(id = R.drawable.ic_verify),
							contentDescription = "Verified Farmer",
							tint = secondaryColor1
						)
					}

					if (buyerOverviewUi.subHeading.isNotEmpty()) {
						VerticalDivider(
							thickness = 2.dp,
							color = greyPrimary3,
						)
					}
					
					buyerOverviewUi.subHeading.forEachIndexed { i, text ->
						Row(
							modifier = Modifier
								.height(IntrinsicSize.Min),
							verticalAlignment = Alignment.CenterVertically,
							horizontalArrangement = Arrangement.spacedBy(4.dp)
						) {
							Text(
								text = text!!,
								style = MaterialTheme.typography.titleMedium,
								color = greyPrimary3
							)
							if (i != buyerOverviewUi.subHeading.lastIndex) {
								VerticalDivider(
									thickness = 2.dp,
									color = greyPrimary3,
								)
							}
						}
					}
				}

				val activeStatusText = if (buyerOverviewUi.isActive) stringResource(R.string.active)
				else stringResource(R.string.inactive)
				val activeStatusBg = if (buyerOverviewUi.isActive) secondaryColor2 else dangerColor
				Box(
					modifier = Modifier
						.clip(RoundedCornerShape(50f))
						.background(activeStatusBg)
						.padding(
							horizontal = 8.dp,
							vertical = 4.dp
						),
					contentAlignment = Alignment.Companion.Center,
				) {
					Text(
						text = activeStatusText,
						color = primaryColor3,
						style = MaterialTheme.typography.labelMedium,
					)
				}
				
				buyerOverviewUi.dailyPrices.forEachIndexed { i, priceUi ->
					if (!expandState && i > 0) return@forEachIndexed
					PriceRow(
						priceUi = priceUi
					)
				}
			}
			
			if (onCall != null) {
				Column(
					modifier = Modifier
						.fillMaxHeight(),
					horizontalAlignment = Alignment.End,
					verticalArrangement = Arrangement.Bottom
				) {
					IconButton(
						modifier = Modifier
							.clip(CircleShape)
							.background(secondaryColor2Trans1),
						onClick = {
							if (buyerOverviewUi.cropType != null){
								onCall(
									buyerOverviewUi.buyerId,
									buyerOverviewUi.cropType,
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
		}
		
		if (buyerOverviewUi.dailyPrices.size > 1 && expandable) {
			HorizontalDivider(
				thickness = 1.dp,
				color = primaryColor2
			)
			
			Row(
				modifier = Modifier
					.fillMaxWidth()
					.clickable {
						onExpand(expandState)
					}
					.padding(4.dp),
				horizontalArrangement = Arrangement.spacedBy(
					4.dp,
					Alignment.CenterHorizontally
				),
				verticalAlignment = Alignment.CenterVertically
			) {
				Text(
					text = if (expandState) stringResource(R.string.close)
						else stringResource(R.string.view_more),
					style = MaterialTheme.typography.bodySmall.copy(
						textDecoration = TextDecoration.Underline
					),
					color = greyPrimary3
				)
			
				Icon(
					imageVector = if (expandState) Icons.Outlined.ArrowDropUp
						else Icons.Outlined.ArrowDropDown,
					contentDescription = ""
				)
			}
		}
	}
}


@Composable
private fun PriceRow(
	priceUi: PriceUi
){
	Row(
		modifier = Modifier
			.fillMaxWidth(),
		horizontalArrangement = Arrangement.SpaceBetween,
		verticalAlignment = Alignment.CenterVertically
	) {
		Text(
			text = priceUi.variety,
			style = MaterialTheme.typography.bodyMedium,
			color = greyPrimary3
		)
		
		Text(
			text = priceUi.price,
			style = MaterialTheme.typography.titleLarge,
			color = greyPrimary2
		)
	}
}

@Preview
@Composable
private fun PriceHolderPreview() {
	PriceHolder(
		buyerOverviewUi = BuyerOverviewUI(
			name = "Abhijaan",
			isBuyerVerified = true,
			isActive = true,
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
		onCall = {a, b -> },
		expanded = true
	)
}