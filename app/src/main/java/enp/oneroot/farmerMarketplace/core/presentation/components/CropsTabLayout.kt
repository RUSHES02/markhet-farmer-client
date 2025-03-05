package enp.oneroot.farmerMarketplace.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.ChatHelper
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.home.presentation.modals.HomeTabIUi
import enp.oneroot.farmerMarketplace.ui.theme.colorText
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor

@Composable
fun CropsTabLayout(
	modifier: Modifier = Modifier,
	cropList: List<Crop>,
	onClick: (Crop) -> Unit,
) {
	
	var selectedTab by remember {
		mutableStateOf(cropList.firstOrNull() ?: Crop())
	}
	var selectedIndex by remember {
		mutableIntStateOf(0)
	}
	val scrollState = rememberScrollState()
	Box(
		modifier = Modifier
		
	) {
		Column(
			modifier = modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min)
				.background(surfaceColor)
				.padding(8.dp)
		) {
			Row(
				modifier = modifier
					.fillMaxWidth()
					.height(IntrinsicSize.Min)
					.horizontalScroll(scrollState)
					.padding(horizontal = 4.dp),
				verticalAlignment = Alignment.CenterVertically,
				horizontalArrangement = Arrangement.spacedBy(8.dp)
			) {
				cropList.forEachIndexed { i, crop ->
					BookingsTab(
						modifier = Modifier
							.padding(start = 0.dp),
						tabUi = HomeTabIUi(
							cropType = crop.cropType!!,
							selected = selectedTab == crop,
							isReadyToHarvest = crop.isReadyToHarvest == true
						),
						onClick = { isSelected ->
							selectedTab = crop
							selectedIndex = i
							onClick(crop)
						}
					)
				}
				
				Spacer(
					modifier = Modifier
						.weight(1f)
						.fillMaxHeight()
						.background(surfaceColor)
				)
			}
		}
	}
}

@Composable
private fun BookingsTab(
	modifier: Modifier = Modifier,
	tabUi: HomeTabIUi,
	onClick: (Boolean) -> Unit
) {
	var isSelected by remember(tabUi.selected) {
		mutableStateOf(tabUi.selected)
	}
	
	Column(
		modifier = modifier
			.width(IntrinsicSize.Min)
			.padding(5.dp)
			.pointerInput(Unit) {
				detectTapGestures(onTap = {
					isSelected = true
					onClick(isSelected)
				})
			},
		verticalArrangement = Arrangement.spacedBy(4.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		CircularCropTile(
			modifier = Modifier,
			cropType = tabUi.cropType,
			selected = isSelected,
			onClick = { selected ->
				isSelected = true
				onClick(isSelected)
			}
		)
		Text(
			text = CropHelper.getCropName(tabUi.cropType).toString(),
			color = if (isSelected) secondaryColor1
					else greySecondary1,
		)
	}
}

@Preview
@Composable
private fun BookingsTabLayoutPreview() {
	CropsTabLayout(
		cropList = listOf(
			Crop(
				cropId = "44444",
				cropType = CropTypes.TENDER_COCONUT,
				farmId = "TODO()"
			),
			Crop(
				cropId = "44444",
				cropType = CropTypes.DRY_COCONUT,
				farmId = "TODO()"
			),
			Crop(
				cropId = "44444",
				cropType = CropTypes.TURMERIC,
				farmId = "TODO()"
			),
			Crop(
				cropId = "44444",
				cropType = CropTypes.BANANA,
				farmId = "TODO()"
			)
		),
		onClick = {},
	)
}

@Composable
fun Int.toDp(): Dp {
	return with(LocalDensity.current) { this@toDp.toDp() }
}