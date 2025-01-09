package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.CircularCropTile
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.home.presentation.modals.HomeTabIUi
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun HomeTabLayout(
	modifier: Modifier = Modifier,
	cropList: List<Crop>,
	onClick: (Crop) -> Unit
) {
	
	var selectedTab by remember {
		mutableStateOf(cropList.first())
	}
	var selectedIndex by remember {
		mutableIntStateOf(0)
	}
	val scrollState = rememberScrollState()
	
	val selectedTabOffset = animateDpAsState(targetValue = (selectedIndex * 95).dp).value
	val scrollOffset = scrollState.value.toDp()
	val indicatorOffset = selectedTabOffset - scrollOffset
	
	Box {
		Column(
			modifier = modifier
				.fillMaxWidth()
				.height(IntrinsicSize.Min)
		) {
			Row(
				modifier = modifier
					.fillMaxWidth()
					.height(IntrinsicSize.Min)
					.horizontalScroll(scrollState)
			) {
				cropList.forEachIndexed { i, crop ->
					Column(
						modifier = Modifier
							.wrapContentSize()
					) {
						HomeTab(
							modifier = Modifier
								.padding(start = 0.dp),
							tabUi = HomeTabIUi(
								cropType = crop.cropType!!,
								selected = selectedTab == crop
							),
							onClick = { isSelected ->
								if (isSelected) {
									selectedTab = crop
									selectedIndex = i
									onClick(crop)
								}
							}
						)
					}
				}
				Spacer(
					modifier = Modifier
						.weight(1f)
						.fillMaxHeight()
						.background(surfaceColor)
				)
			}
		}
		
		Image(
			painter = painterResource(R.drawable.img_tab_indicator),
			contentDescription = null,
			modifier = Modifier
				.align(Alignment.BottomStart)
				.offset(x = indicatorOffset)
				.width(95.dp),
			contentScale = ContentScale.Crop
		)
	}
}

@Composable
fun HomeTab(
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
			.pointerInput(Unit) {
				detectTapGestures(onTap = {
					isSelected = !isSelected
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
			CircularCropTile(
				modifier = Modifier
					.align(Alignment.Center),
				cropType = tabUi.cropType,
				selected = isSelected,
				onClick = { selected ->
					if (selected) {
						isSelected = !isSelected
						onClick(isSelected)
					}
				}
			)
			if (isSelected) {
				Icon(
					modifier = Modifier
						.align(Alignment.BottomEnd),
					imageVector = ImageVector.vectorResource(R.drawable.ic_add_outline),
					contentDescription = "Add Images",
					tint = secondaryColor1
				)
			}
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

@Preview
@Composable
private fun HomeTabLayoutPreview() {
	HomeTabLayout(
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
		onClick = {}
	)
}

@Composable
fun Int.toDp(): Dp {
	return with(LocalDensity.current) { this@toDp.toDp() }
}