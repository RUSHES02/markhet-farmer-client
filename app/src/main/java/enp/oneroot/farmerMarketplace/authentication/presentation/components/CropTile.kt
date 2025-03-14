package enp.oneroot.farmerMarketplace.authentication.presentation.components

import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary2
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropsPic
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getExtraCropTranslate
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getOtherCropPic
import enp.oneroot.farmerMarketplace.ui.theme.accentColor1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2

@Composable
fun CropTile(
	onClick: (Boolean) -> Unit,
	selected: Boolean = false,
	name: String,
	other: Boolean = false
) {
	var isSelected by remember(selected) {
		mutableStateOf(selected)
	}
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	Column(
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.spacedBy(6.dp)
	) {
		Box(
			modifier = Modifier
				.width(77.dp)
				.aspectRatio(1f)
				.clip(RoundedCornerShape(40f))
				.background(
					if (isSelected) {
						secondaryColor2Trans1
					} else {
						Color.Transparent
					}
				)
				.border(
					1.dp,
					if (isSelected) {
						secondaryColor1
					} else {
						greyTertiary2
					},
					shape = RoundedCornerShape(40f)
				)
				.clickable {
					isSelected = !isSelected
					onClick(isSelected)
				},
		) {
			if (other) {
				Text(
					modifier = Modifier
						.fillMaxWidth()
						.background(accentColor1)
						.padding(4.dp)
						.align(Alignment.TopStart),
					text = stringResource(R.string.coming_soon),
					style = MaterialTheme.typography.labelSmall,
					textAlign = TextAlign.Center
				)
			}
			if (name != "Other") {
				if (!other) {
					Image(
						modifier = Modifier
							.fillMaxSize(),
						painter = painterResource(id = getCropsPic(getCropType(name))),
						contentScale = ContentScale.Crop,
						contentDescription = name
					)
				} else {
					Image(
						modifier = Modifier
							.fillMaxSize(),
						painter = painterResource(getOtherCropPic(name)),
						contentScale = ContentScale.Crop,
						contentDescription = name
					)
				}
			}else {
				Icon(
					modifier = Modifier
						.fillMaxSize()
						.padding(30.dp),
					imageVector = ImageVector.vectorResource(R.drawable.ic_add),
					contentDescription = "Add",
					tint = greySecondary2
				)
			}
		}
		
		val cropName = if (other) getExtraCropTranslate(name, lngTag)
		else getCropName(getCropType(name), lngTag)
		Text(
			text = if (name.equals("Other")) stringResource(R.string.other_crops) else cropName,
			color = if (isSelected) {
				secondaryColor1
			} else {
				greySecondary1
			}
		)
	}
}

@Preview
@Composable
private fun CropTilePreview() {
	CropTile(
		onClick = {  },
		selected = true,
		name = "Other"
	)
}