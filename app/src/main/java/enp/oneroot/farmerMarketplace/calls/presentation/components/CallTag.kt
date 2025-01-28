package enp.oneroot.farmerMarketplace.calls.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.calls.domain.modal.CallType
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1

@Composable
fun CallTag(
	callType: CallType,
) {
	val text = when(callType){
		CallType.MISSED -> stringResource(R.string.missed)
		CallType.DIALED -> stringResource(R.string.outgoing)
		CallType.RECEIVED -> stringResource(R.string.incoming)
	}
	val icon = when(callType){
		CallType.MISSED -> R.drawable.ic_missed
		CallType.DIALED -> R.drawable.ic_outgoing
		CallType.RECEIVED -> R.drawable.ic_incoming
	}
	val color = when(callType){
		CallType.MISSED -> dangerColor
		CallType.DIALED -> secondaryColor1
		CallType.RECEIVED -> greySecondary1
	}
	
	Row(
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(4.dp)
	) {
		Icon(
			imageVector = ImageVector.vectorResource(icon),
			contentDescription = "",
			tint = color
		)
		Text(
			text = text,
			color = color,
			style = MaterialTheme.typography.bodySmall
		)
	}
}