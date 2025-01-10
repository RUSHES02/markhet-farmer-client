package com.example.markhetfarmerclient.core.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.core.domain.CropTypes
import com.example.markhetfarmerclient.core.presentation.utils.getCropName
import com.example.markhetfarmerclient.core.presentation.utils.getCropsPic
import com.example.markhetfarmerclient.ui.theme.colorTransparent
import com.example.markhetfarmerclient.ui.theme.greyTertiary2
import com.example.markhetfarmerclient.ui.theme.secondaryColor2
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans1

@Composable
fun CircularCropTile(
	modifier: Modifier = Modifier,
	cropType: CropTypes,
	selected: Boolean = false,
	onClick: (Boolean) -> Unit = { }
) {
	
	var isSelected by remember(selected) {
		mutableStateOf(selected)
	}
	LaunchedEffect(selected) {
		isSelected = selected
	}
	Box(
		modifier = modifier
			.clip(CircleShape)
			.width(75.dp)
			.aspectRatio(1f)
			.background(
				if (isSelected) {
					secondaryColor2Trans1
				} else {
					colorTransparent
				}
			)
			.border(
				1.dp,
				if (isSelected) {
					secondaryColor2Trans1
				} else {
					greyTertiary2
				},
				shape = CircleShape
			)
			.clickable {
				onClick(isSelected)
			}
			.padding(10.dp),
		contentAlignment = Alignment.Companion.Center
	) {
		Image(
			modifier = Modifier
				.fillMaxSize(),
			painter = painterResource(
				id = getCropsPic(
					cropType
				)
			),
			contentScale = ContentScale.Companion.Crop,
			contentDescription = getCropName(
				cropType
			)
		)
	}
}

@Preview
@Composable
private fun CircularCropTilePreview() {
	CircularCropTile(
		cropType = CropTypes.TENDER_COCONUT,
		selected = false,
		onClick = {  }
	)
}