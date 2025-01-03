package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.components.CircularCropTile
import com.example.markhetfarmerclient.home.presentation.modals.HomeTabIUi
import com.example.markhetfarmerclient.ui.theme.colorTransparent
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.surfaceColor
import com.example.markhetfarmerclient.R

@Composable
fun HomeTabLayout() {
	Row(
		modifier = Modifier
			.horizontalScroll(rememberScrollState())
	) {
	
	}
}

@Composable
fun HomeTab(
	tabUi: HomeTabIUi,
){
	var isSelected by remember(tabUi.selected) {
		mutableStateOf(tabUi.selected)
	}
	
	Column(
		modifier = Modifier
			.width(IntrinsicSize.Min)
			.background(
				if (isSelected) colorTransparent
				else surfaceColor
			)
	) {
		Box(
			modifier = Modifier
				.background(surfaceColor)
				.padding(10.dp)
		) {
			CircularCropTile(
				modifier = Modifier
					.align(Alignment.Center),
				cropType = tabUi.cropType,
				selected = isSelected,
				onClick = { }
			)
			if (isSelected){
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
				.offset(y = -1.dp),
			painter = painterResource(R.drawable.img_tab_indicator),
			contentDescription = null,
			contentScale = ContentScale.Crop
		)
	}
	
}

@Preview
@Composable
fun HomeTabPreview() {
	HomeTab(
		tabUi = HomeTabIUi(
			cropType = CropTypes.TENDER_COCONUT,
			selected = true
		)
	)
}