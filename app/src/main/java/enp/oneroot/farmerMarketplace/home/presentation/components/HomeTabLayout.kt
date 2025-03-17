package enp.oneroot.farmerMarketplace.home.presentation.components

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.CircularCropTile
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropName
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.home.presentation.modals.HomeTabIUi
import enp.oneroot.farmerMarketplace.ui.theme.colorTransparent
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2
import enp.oneroot.farmerMarketplace.ui.theme.greyTertiary2
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor3
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import org.koin.compose.koinInject

@Composable
fun HomeTabLayout(
	modifier: Modifier = Modifier,
	crops: List<Crop>,
	onClick: (Crop?) -> Unit,
	addCrop: () -> Unit,
	extraCrops: Boolean = false,
	selectedCrop: Crop
) {
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	var cropList by remember(crops) {
		mutableStateOf(crops)
	}
	var selectedTab by remember(selectedCrop) {
		mutableStateOf(selectedCrop)
	}
	LaunchedEffect(selectedCrop) {
		selectedTab = selectedCrop
	}
	var selectedIndex by remember {
		mutableIntStateOf(0)
	}
	val scrollState = rememberScrollState()
	
	val selectedTabOffset = animateDpAsState(targetValue = (selectedIndex * 95).dp).value
	val scrollOffset = scrollState.value.toDp()
	val indicatorOffset = selectedTabOffset - scrollOffset
	
	LaunchedEffect(crops) {
		cropList = crops
	}
	Box(
		modifier = Modifier
		
	) {
		Column(
			modifier = modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min)
				.background(surfaceColor)
		) {
			Row(
				modifier = modifier
					.fillMaxWidth()
					.height(IntrinsicSize.Min)
					.horizontalScroll(scrollState)
					.padding(horizontal = 8.dp),
				verticalAlignment = Alignment.CenterVertically,
			) {
				Log.d("HomeTabLayout", "CropList: $cropList")
				cropList.forEachIndexed { i, crop ->
					HomeTab(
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
				
				HelperTabs(
					icon = R.drawable.ic_add,
					label = stringResource(R.string.add_new),
					onClick = {
						addCrop()
					},
				)
				
				if (extraCrops) {
					HelperTabs(
						icon = R.drawable.ic_others,
						label = stringResource(R.string.other_crops),
						selected = selectedIndex == cropList.size,
						onClick = {
							mixPanel.track("ComingSoonCropClicked")
							cleverTap.pushEvent("ComingSoonCropClicked")
							selectedTab = Crop()
							selectedIndex = cropList.size + 1
							onClick(null)
						},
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
		
		Row(
			modifier = Modifier
				.align(Alignment.BottomStart)
				.padding(horizontal = 8.dp)
		) {
			Image(
				painter = painterResource(R.drawable.img_tab_indicator),
				contentDescription = null,
				modifier = Modifier
					.offset(x = indicatorOffset)
					.width(95.dp),
				contentScale = ContentScale.Crop
			)
		}
	}
}

@Composable
private fun HomeTab(
	modifier: Modifier = Modifier,
	tabUi: HomeTabIUi,
	onClick: (Boolean) -> Unit
) {
	var isSelected by remember(tabUi.selected) {
		mutableStateOf(tabUi.selected)
	}
	val lngTag = AppCompatDelegate.getApplicationLocales().toLanguageTags()
	
	Column(
		modifier = modifier
			.width(IntrinsicSize.Min)
			.pointerInput(Unit) {
				detectTapGestures(onTap = {
					isSelected = true
					onClick(isSelected)
				})
			}
	) {
		Box(
			modifier = Modifier
				.background(surfaceColor)
				.border(1.dp, surfaceColor)
				.padding(10.dp)
		) {
			Column(
				modifier = Modifier
					.align(Alignment.Center),
				verticalArrangement = Arrangement.spacedBy(4.dp),
				horizontalAlignment = Alignment.CenterHorizontally
			) {
				RTHTag(
					isReadyToHarvest = tabUi.isReadyToHarvest
				)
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
					text = getCropName(tabUi.cropType, lngTag),
					color = if (isSelected) {
						secondaryColor1
					} else {
						greySecondary1
					},
					style = MaterialTheme.typography.labelSmall
				)
			}
//			if (isSelected) {
//				Icon(
//					modifier = Modifier
//						.align(Alignment.BottomEnd),
//					imageVector = ImageVector.vectorResource(R.drawable.ic_add_outline),
//					contentDescription = "Add Images",
//					tint = secondaryColor1
//				)
//			}
		}
		Box(
			modifier = Modifier
				.background(surfaceColor)
				.width(95.dp)
				.height(30.dp)
				.padding(0.dp)
		){}
	}
}

@Composable
private fun RTHTag(
	isReadyToHarvest: Boolean
){
	Row (
		modifier = Modifier
			.clip(RoundedCornerShape(20f))
			.background(if (isReadyToHarvest) secondaryColor1 else dangerColor)
			.padding(2.dp),
		verticalAlignment = Alignment.CenterVertically,
		horizontalArrangement = Arrangement.spacedBy(2.dp)
	){
		Box(
			modifier = Modifier
				.size(5.dp)
				.background(color = primaryColor3, shape = CircleShape)
		)
		
		Text(
			text = if (isReadyToHarvest) stringResource(R.string.on) else stringResource(R.string.off),
			style = MaterialTheme.typography.labelSmall,
			color = primaryColor3
		)
	}
}

@Composable
fun Int.toDp(): Dp {
	return with(LocalDensity.current) { this@toDp.toDp() }
}

@Composable
private fun HelperTabs(
	modifier: Modifier = Modifier,
	icon: Int,
	label: String,
	selected: Boolean = false,
	onClick: () -> Unit
){
	Column(
		modifier = Modifier
			.clickable {
				onClick()
			},
		verticalArrangement = Arrangement.spacedBy(4.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Spacer(modifier = Modifier.size(10.dp))
		Box(
			modifier = modifier
				.clip(CircleShape)
				.width(75.dp)
				.aspectRatio(1f)
				.background(colorTransparent)
				.border(
					1.dp, greyTertiary2,
					shape = CircleShape
				)
				.padding(10.dp),
			contentAlignment = Alignment.Companion.Center
		) {
			Column(
				horizontalAlignment = Alignment.CenterHorizontally
			) {
				Icon(
					modifier = Modifier
						.size(25.dp),
					imageVector = ImageVector.vectorResource(icon),
					contentDescription = "Add Images",
					tint = greySecondary2,
				)
			}
		}
		Text(
			text = label,
			color = if (selected) {
				secondaryColor1
			} else {
				greySecondary1
			},
			style = MaterialTheme.typography.labelSmall
		)
		Box(
			modifier = Modifier
				.background(surfaceColor)
				.width(95.dp)
				.height(30.dp)
				.padding(0.dp)
		){}
	}
}

@Preview
@Composable
private fun HomeTabLayoutPreview() {
	HomeTabLayout(
		crops = listOf(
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
		addCrop = {  },
		extraCrops = true,
		selectedCrop = Crop(
			cropType = CropTypes.TENDER_COCONUT
		)
	)
}