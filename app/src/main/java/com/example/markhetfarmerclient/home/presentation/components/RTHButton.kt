package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.rememberSwipeableState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.ui.theme.accentColor1
import com.example.markhetfarmerclient.ui.theme.greySecondary2
import com.example.markhetfarmerclient.ui.theme.primaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.surfaceColor
import kotlin.math.roundToInt
import androidx.compose.runtime.getValue

@Composable
fun RTHButton() {
}
enum class ConfirmationState {
	DEFAULT,
	CONFIRMED
}

@Composable
private fun DraggableControl(
	modifier: Modifier,
	progress: Float,
	icon: Int,
	confirmationState: ConfirmationState,
	color: Color
) {
	val state by remember(confirmationState) {
		mutableStateOf(confirmationState)
	}
	
	Box(
		modifier = modifier
			.padding(4.dp)
			.shadow(
				elevation = 2.dp,
				CircleShape,
				clip = false
			)
			.background(surfaceColor, CircleShape),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = ImageVector.vectorResource(icon),
			contentDescription = "Confirm Icon",
			tint = color
		)
	}
}

@ExperimentalMaterialApi
@Composable
fun ConfirmationButton(
	modifier: Modifier = Modifier
) {
	val width = 350.dp
	val dragSize = 50.dp
	val swipeableState = rememberSwipeableState(initialValue = ConfirmationState.DEFAULT)
	val sizePx = with(LocalDensity.current) {
		(width - dragSize).toPx()
	}
	val anchors = mapOf(0f to ConfirmationState.DEFAULT, sizePx to ConfirmationState.CONFIRMED)
	val progress = remember {
		derivedStateOf {
			if (swipeableState.offset.value == 0f) 0f else swipeableState.offset.value / sizePx
		}
	}
	
	val icon by remember {
		derivedStateOf {
			when (swipeableState.currentValue) {
				ConfirmationState.DEFAULT -> R.drawable.ic_arrow_right // Replace with your icon
				ConfirmationState.CONFIRMED -> R.drawable.ic_correct // Replace with your icon
			}
		}
	}
	
	val boxColor by animateColorAsState(
		targetValue = when (swipeableState.currentValue) {
			ConfirmationState.DEFAULT -> accentColor1
			ConfirmationState.CONFIRMED -> secondaryColor1
		},
		animationSpec = tween(durationMillis = 500)
	)
	
	val contentColor by animateColorAsState(
		targetValue = when (swipeableState.currentValue) {
			ConfirmationState.DEFAULT -> greySecondary2
			ConfirmationState.CONFIRMED -> secondaryColor1
		},
		animationSpec = tween(durationMillis = 500)
	)
	
	val textColor by animateColorAsState(
		targetValue = when (swipeableState.currentValue) {
			ConfirmationState.DEFAULT -> greySecondary2
			ConfirmationState.CONFIRMED -> primaryColor1
		},
		animationSpec = tween(durationMillis = 500)
	)
	
	// Animate text content based on the current state
	val confirmationText = when (swipeableState.currentValue) {
		ConfirmationState.DEFAULT -> "Slide when farm is ready to harvest."
		ConfirmationState.CONFIRMED -> "Ready for Harvest!"
	}
	
	Box(
		modifier = modifier
			.width(width)
			.swipeable(
				state = swipeableState,
				anchors = anchors,
				thresholds = { _, _ -> FractionalThreshold(0.5f) },
				orientation = Orientation.Horizontal
			)
			.background(boxColor, RoundedCornerShape(dragSize))
	) {
		Column(
			Modifier
				.align(Alignment.Center) ,
			horizontalAlignment = Alignment.CenterHorizontally
		) {
			Text(
				text = confirmationText,
				color = textColor,
				style = MaterialTheme.typography.bodyMedium
			)
		}
		
		DraggableControl(
			modifier = Modifier
				.offset {
					IntOffset(swipeableState.offset.value.roundToInt(), 0)
				}
				.size(dragSize),
			progress = progress.value,
			confirmationState = swipeableState.currentValue,
			icon = icon,
			color = contentColor
		)
	}
}
fun calculateTrackColor(swipeFraction: Float): Color {
	val endOfColorChangeFraction = 0.4f
	val fraction = (swipeFraction / endOfColorChangeFraction).coerceIn(0f..1f)
	return lerp(accentColor1, secondaryColor1, fraction)
}