package enp.oneroot.farmerMarketplace.notification.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.core.presentation.components.ButtonType
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor3
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1

@Composable
fun ActionButton(
	onClick: () -> Unit,
	color: Color = secondaryColor1,
	buttonType: ButtonType = ButtonType.PRIMARY,
	icon: Int,
	label: String
) {
	val containerColor =
		if (buttonType == ButtonType.PRIMARY) color
		else primaryColor3
		
	val borderColor = color
	val contentColor =
		if (buttonType == ButtonType.PRIMARY) primaryColor3
		else color
		
	Column(
		modifier = Modifier
			.clickable{
				onClick()
			},
		verticalArrangement = Arrangement.spacedBy(4.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		IconButton(
			onClick = {
				onClick()
			},
			modifier = Modifier
				.size(50.dp)
				.clip(RoundedCornerShape(20f))
				.background(containerColor)
				.border(
					width = 1.dp,
					shape = RoundedCornerShape(20f),
					color = borderColor
				),
			colors = IconButtonDefaults.iconButtonColors(
				containerColor = containerColor,
				contentColor = contentColor,
			),
		) {
			Icon(
				imageVector = ImageVector.vectorResource(id = icon),
				contentDescription = "Add"
			)
		}
		
		Text(
			text = label,
			style = MaterialTheme.typography.labelMedium,
			color = primaryColor3
		)
	}
}