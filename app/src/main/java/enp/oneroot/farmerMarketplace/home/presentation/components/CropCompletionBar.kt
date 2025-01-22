package enp.oneroot.farmerMarketplace.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.home.domain.modal.CropProfileStatus
import enp.oneroot.farmerMarketplace.home.presentation.modals.CropStatusUi
import enp.oneroot.farmerMarketplace.ui.theme.colorTransparent
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary2
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary3
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary1
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary2
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.R

@Composable
fun CropCompletionBar(
	modifier: Modifier = Modifier,
	bookingStatus: CropProfileStatus
) {
	
	var CropStatusList = mutableListOf(
		CropStatusUi(
			status = CropProfileStatus.RTH,
			heading = stringResource(R.string.step_1),
			subheading = stringResource(R.string.switch_on),
			barType = CropStatusBarType.COMPLETED,
			icon = R.drawable.ic_switch,
		),
		CropStatusUi(
			status = CropProfileStatus.FILL_FORM,
			heading = stringResource(R.string.step_2),
			subheading = stringResource(R.string.fill_form),
			barType = CropStatusBarType.COMPLETED,
			icon = R.drawable.ic_form,
		),
		CropStatusUi(
			status = CropProfileStatus.GET_BUYERS,
			heading = stringResource(R.string.step_3),
			subheading = stringResource(R.string.get_buyers),
			barType = CropStatusBarType.COMPLETED,
			icon = R.drawable.ic_people,
		),
	)
	
	var found = false
	Row(
		modifier = modifier
	) {
		CropStatusList.forEachIndexed { index, progress ->
			if (found){
				StatusTab(status = progress.copy(barType = CropStatusBarType.INCOMPLETE))
			}else {
				if (progress.status == bookingStatus) {
					StatusTab(status = progress.copy(barType = CropStatusBarType.CURRENT))
					found = true
				}
			}
			if (!found) {
				StatusTab(status = progress.copy(barType = CropStatusBarType.COMPLETED))
			}
		}
	}
}

@Preview(showBackground = true)
@Composable
private fun BookingStatusBarPreview() {
	CropCompletionBar(
		bookingStatus = CropProfileStatus.GET_BUYERS
	)
}

@Composable
private fun StatusTab(status: CropStatusUi){
	Row (
		verticalAlignment = Alignment.Top,
		horizontalArrangement = Arrangement.SpaceEvenly
	) {
		if (status.status != CropProfileStatus.RTH) {
			StatusLine(type = status.barType)
		}
		Column (
			modifier = Modifier,
			verticalArrangement = Arrangement.spacedBy(8.dp),
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			StatusStop(
				type = status.barType,
				icon = status.icon
			)
			
			Column(
				modifier = Modifier
					.width(IntrinsicSize.Min),
				horizontalAlignment = Alignment.CenterHorizontally,
			) {
				Text(
					modifier = Modifier
						.wrapContentWidth(),
					text = status.heading,
					style = MaterialTheme.typography.bodySmall,
					color = greyPrimary2,
				)
				Text(
					text = status.subheading,
					style = MaterialTheme.typography.labelMedium,
					color = greyPrimary3,
					textAlign = TextAlign.Center
				)
			}
		}
	}
}

@Composable
private fun StatusLine(type: CropStatusBarType){
	Box(
		modifier = Modifier
			.height(40.dp),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = ImageVector.vectorResource(R.drawable.status_line),
			contentDescription = "",
			tint = if (type != CropStatusBarType.INCOMPLETE) secondaryColor1
			else greyTertiary1
		)
	}
}

@Composable
private fun StatusStop(
	icon: Int,
	type: CropStatusBarType,
){
	Box(
		modifier = Modifier
			.size(40.dp)
			.border(
				width = 1.dp,
				shape = CircleShape,
				color = if (type != CropStatusBarType.INCOMPLETE) secondaryColor1
				else colorTransparent
			)
			.padding(3.dp)
			.background(
				if (type != CropStatusBarType.INCOMPLETE) secondaryColor1
				else greyTertiary2,
				shape = CircleShape
			)
			.padding(4.dp),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = if (type == CropStatusBarType.COMPLETED) ImageVector.vectorResource(R.drawable.ic_correct)
			else ImageVector.vectorResource(icon),
			contentDescription = "",
			tint = if (type != CropStatusBarType.INCOMPLETE) primaryColor1
			else greySecondary3
		)
	}
}

enum class CropStatusBarType {
	COMPLETED,
	INCOMPLETE,
	CURRENT,
}