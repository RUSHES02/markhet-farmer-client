package enp.oneroot.farmerMarketplace.core.presentation.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.BuildConfig
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(
	title: String,
	onBackClick: (() -> Unit)? = null,
	icon: Int? = null,
	onIconClick: () -> Unit = {}
) {
	TopAppBar(
		title = {
			Box(
				modifier = Modifier.fillMaxWidth(),
			) {
				if (onBackClick != null) {
					IconButton(
						modifier = Modifier
							.align(Alignment.CenterStart),
						onClick = {
							onBackClick()
						}
					) {
						Icon(
							imageVector = ImageVector.vectorResource(R.drawable.ic_back),
							contentDescription = "Back",
							tint = greyPrimary1
						)
					}
				}
				Text(
					modifier = Modifier
						.align(Alignment.Center),
					text = title,
					color = greyPrimary1,
					style = MaterialTheme.typography.headlineMedium
				)
				if (icon != null) {
					IconButton(
						modifier = Modifier
							.align(Alignment.CenterEnd),
						onClick = {
							onIconClick()
						},
						colors = IconButtonDefaults.iconButtonColors(
							containerColor = secondaryColor2Trans1
						)
					) {
						Icon(
							modifier = Modifier
								.size(16.dp),
							imageVector = ImageVector.vectorResource(icon),
							contentDescription = "Customer Support",
							tint = secondaryColor1
						)
					}
				}
			}
		},
		colors = TopAppBarDefaults.topAppBarColors(
			containerColor = surfaceColor
		),
		expandedHeight = 50.dp
	)
}