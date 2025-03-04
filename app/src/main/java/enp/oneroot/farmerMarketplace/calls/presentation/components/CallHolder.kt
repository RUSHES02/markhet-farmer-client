package enp.oneroot.farmerMarketplace.calls.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.calls.domain.modal.CallType
import enp.oneroot.farmerMarketplace.calls.presentation.modals.CallHolderUi
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.CircularCropTile
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary4
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1

@Composable
fun CallHolder(
	modifier: Modifier = Modifier,
	callHolderUi: CallHolderUi,
	createCall: (String, CropTypes, String) -> Unit,
) {
	Row(
		modifier = modifier
			.height(IntrinsicSize.Min),
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(4.dp)
	) {
		CircularCropTile(cropType = callHolderUi.cropType)
		
		Column(
			modifier = Modifier
				.weight(1f),
			verticalArrangement = Arrangement.spacedBy(4.dp)
		){
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				Text(
					text = callHolderUi.name,
					style = MaterialTheme.typography.labelMedium,
					color = greyPrimary3
				)
				if (callHolderUi.taluk.isNotEmpty()) {
					VerticalDivider(
						thickness = 2.dp,
						color = greyPrimary3,
					)
					Text(
						text = callHolderUi.taluk,
						style = MaterialTheme.typography.titleMedium,
						color = greyPrimary3
					)
				}
			}
			
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
//				Text(
//					text = callHolderUi.price,
//					style = MaterialTheme.typography.titleMedium,
//					color = greySecondary2
//				)
//
//				Box(
//					modifier = Modifier
//						.padding(horizontal = 2.dp)
//						.size(3.dp)
//						.background(color = greySecondary2, shape = CircleShape)
//				)
				
				Text(
					text = callHolderUi.lastUpdated,
					style = MaterialTheme.typography.titleMedium,
					color = greySecondary2
				)
			}
			
			Row(
				modifier = Modifier
					.height(IntrinsicSize.Min),
				horizontalArrangement = Arrangement.spacedBy(4.dp),
				verticalAlignment = Alignment.CenterVertically
			) {
				CallTag(
					callType = callHolderUi.callType,
				)
				
				Text(
					text = callHolderUi.timeStamp,
					style = MaterialTheme.typography.bodySmall,
					color = greySecondary4
				)
			}
		}
		
		Column (
			modifier = Modifier
				.fillMaxHeight(),
			verticalArrangement = Arrangement.Center,
			horizontalAlignment = Alignment.End
		){
			IconButton(
				modifier = Modifier
					.clip(CircleShape)
					.background(secondaryColor2Trans1),
				onClick = {
					createCall(
						callHolderUi.buyerId,
						callHolderUi.cropType,
						callHolderUi.cropId
					)
				}
			) {
				Icon(
					imageVector = ImageVector.vectorResource(id = R.drawable.ic_call),
					contentDescription = "Call",
					tint = secondaryColor1
				)
			}
			
			callHolderUi.duration?.let {
				Text(
					text = it,
					style = MaterialTheme.typography.bodyLarge,
					color = greySecondary4
				)
			}
		}
	}
}

@Preview
@Composable
private fun CallHolderPreview() {
	CallHolder(
		callHolderUi = CallHolderUi(
			name = "Abhijaan",
			taluk = "Village",
			distance = "26 km",
			callType = CallType.MISSED,
			timeStamp = "55:55:55",
			cropId = "TODO()",
			cropType = CropTypes.TENDER_COCONUT,
			buyerId = "TODO()",
			date = null,
			price = "26/nut",
			lastUpdated = "TODO()",
		),
		createCall = {b, c, d -> },
	)
}