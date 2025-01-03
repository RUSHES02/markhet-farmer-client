package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.CircularCropTile
import com.example.markhetfarmerclient.home.presentation.modals.HomeTabIUi
import com.example.markhetfarmerclient.ui.theme.colorTransparent
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun HomeTabLayout(
	modifier: Modifier = Modifier,
	cropList: List<CropTypes>
) {
	
	var selectedTab by remember {
		mutableStateOf(cropList.first())
	}
	
	Row(
		modifier = modifier
			.fillMaxWidth()
			.height(IntrinsicSize.Min)
			.horizontalScroll(rememberScrollState())
	) {
		cropList.forEach { cropType ->
			HomeTab(
				modifier = Modifier
					.padding(start = 0.dp),
				tabUi = HomeTabIUi(
					cropType = cropType,
					selected = selectedTab == cropType
				),
				onClick = { isSelected ->
					if (isSelected){
						selectedTab = cropType
					}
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
			.background(if (isSelected) colorTransparent else surfaceColor) // Animated background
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
		Image(
			modifier = Modifier
				.fillMaxWidth()
				.padding(0.dp),
			painter = painterResource(R.drawable.img_tab_indicator),
			contentDescription = null,
			contentScale = ContentScale.Crop
		)
	}
}


//@Preview
//@Composable
//private fun HomeTabPreview() {
//	HomeTab(
//		tabUi = HomeTabIUi(
//			cropType = CropTypes.TENDER_COCONUT,
//			selected = true
//		)
//	)
//}

@Preview
@Composable
private fun HomeTabLayoutPreview() {
	HomeTabLayout(
		cropList = listOf(
			CropTypes.TENDER_COCONUT,
			CropTypes.TURMERIC,
			CropTypes.DRY_COCONUT,
			CropTypes.BANANA
		)
	)
}