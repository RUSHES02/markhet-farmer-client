package enp.oneroot.farmerMarketplace.home.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.rememberSwipeableState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.ui.theme.accentColor1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import kotlin.math.roundToInt

enum class ConfirmationState {
	DEFAULT,
	CONFIRMED
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun RTHButton(
	modifier: Modifier = Modifier.fillMaxWidth(),
	dragSize: Dp = 50.dp,
	initialConfirmationState: ConfirmationState = ConfirmationState.DEFAULT,
	onConfirmed: (Boolean) -> Unit = {}
) {
	val rememberedState = rememberUpdatedState(initialConfirmationState) // Ensure updates are tracked
	val swipeableState = remember { SwipeableState(initialConfirmationState) } // Don't use rememberSwipeableState
	var isInitialLaunch by remember { mutableStateOf(true) }
	val trackWidth = remember { mutableStateOf(0) }
	
	LaunchedEffect(rememberedState.value) {
		// Ensures the state updates when the prop changes
		if (swipeableState.currentValue != rememberedState.value) {
			swipeableState.animateTo(rememberedState.value)
		}
	}
	
	val dragSizePx = with(LocalDensity.current) { dragSize.toPx() }
	val sizePx = with(LocalDensity.current) { trackWidth.value - dragSizePx }
	val anchors = mapOf(0f to ConfirmationState.DEFAULT, sizePx to ConfirmationState.CONFIRMED)
	
	val progress by remember {
		derivedStateOf {
			(swipeableState.offset.value / sizePx).coerceIn(0f..1f)
		}
	}
	
	val icon by remember {
		derivedStateOf {
			when (swipeableState.currentValue) {
				ConfirmationState.DEFAULT -> R.drawable.ic_arrow_right
				ConfirmationState.CONFIRMED -> R.drawable.ic_correct
			}
		}
	}
	
	val boxColor by animateColorAsState(
		targetValue = if (swipeableState.currentValue == ConfirmationState.CONFIRMED)
			secondaryColor1
		else
			lerp(accentColor1, secondaryColor1, progress),
		animationSpec = tween(durationMillis = 300)
	)
	
	val textColor by animateColorAsState(
		targetValue = if (swipeableState.currentValue == ConfirmationState.CONFIRMED)
			primaryColor1
		else
			greySecondary2,
		animationSpec = tween(durationMillis = 300)
	)
	
	val confirmationText = when (swipeableState.currentValue) {
		ConfirmationState.DEFAULT -> stringResource(R.string.slide_to_rth)
		ConfirmationState.CONFIRMED -> stringResource(R.string.confirmed)
	}
	
	Box(
		modifier = modifier
			.height(dragSize * 1.1f)
			.background(boxColor, RoundedCornerShape(100f))
			.onSizeChanged { trackWidth.value = it.width }
			.swipeable(
				state = swipeableState,
				anchors = anchors,
				thresholds = { _, _ -> FractionalThreshold(0.5f) },
				orientation = Orientation.Horizontal,
				resistance = null
			),
	) {
		Text(
			text = confirmationText,
			modifier = Modifier
				.align(Alignment.Center)
				.padding(horizontal = 16.dp),
			color = textColor,
			style = MaterialTheme.typography.bodyMedium,
			textAlign = TextAlign.Center
		)
		
		Row(
			modifier = Modifier
				.fillMaxWidth()
				.align(Alignment.Center),
			verticalAlignment = Alignment.CenterVertically
		) {
			DraggableControl(
				modifier = Modifier
					.offset {
						IntOffset(swipeableState.offset.value.roundToInt(), 0)
					}
					.size(dragSize),
				icon = icon,
			)
		}
	}
	
	// Trigger onConfirmed callback when state changes to CONFIRMED
	LaunchedEffect(swipeableState.currentValue) {
		if (!isInitialLaunch) {
			onConfirmed(swipeableState.currentValue == ConfirmationState.CONFIRMED)
		} else {
			isInitialLaunch = false
		}
	}
}


@Composable
private fun DraggableControl(
	modifier: Modifier,
	icon: Int,
) {
	Box(
		modifier = modifier
			.padding(4.dp)
			.shadow(
				elevation = 16.dp,
				shape = CircleShape,
				clip = false
			)
			.background(surfaceColor, CircleShape),
		contentAlignment = Alignment.Center
	) {
		Icon(
			imageVector = ImageVector.vectorResource(id = icon),
			contentDescription = "Confirmation Icon",
			tint = greySecondary2
		)
	}
}