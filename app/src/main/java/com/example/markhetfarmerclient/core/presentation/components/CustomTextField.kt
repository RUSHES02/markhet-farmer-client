package com.example.markhetfarmerclient.core.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary1
import com.example.markhetfarmerclient.ui.theme.greySecondary4
import com.example.markhetfarmerclient.ui.theme.greyTertiary1
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetfarmerclient.ui.theme.surfaceColor
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.ui.theme.primaryColor3

@Composable
fun CustomTextField(
	modifier: Modifier = Modifier,
	label: String,
	mandatoryField: Boolean = false,
	placeholder: String,
	description: String = "",
	error: String = "",
	maxLines: Int = 1,
	value: String,
	trailing: String? = null,
	readOnly: Boolean = false,
	onValueChange: (String) -> Unit,
	keyboardOptions: KeyboardOptions? = null,
	actions: ImeActions = ImeActions.NEXT,
	onClick: () -> Unit = {}
) {
	
	val source = remember {
		MutableInteractionSource()
	}
	if (source.collectIsPressedAsState().value) {
		Log.d("OutlinedTextField", "interaction")
		onClick()
	}
	val errorLabel by remember(error) {
		mutableStateOf(error)
	}
	
	Column(
		modifier = Modifier
			.clickable{
				onClick()
			},
		verticalArrangement = Arrangement.spacedBy(4.dp),
		horizontalAlignment = Alignment.Start
	) {
		Row (
			horizontalArrangement = Arrangement.spacedBy(4.dp),
		){
			Text(
				modifier = Modifier
					.wrapContentHeight()
					.padding(),
				text = label,
				style = MaterialTheme.typography.bodyMedium,
				color = greySecondary1
			)
			if (mandatoryField) {
				Text(
					modifier = Modifier
						.wrapContentHeight(),
					text = "*",
					style = MaterialTheme.typography.bodyMedium,
					color = dangerColor
				)
			}
		}
		
		if (description.isNotEmpty()) {
			Text(
				modifier = Modifier
					.wrapContentHeight()
					.padding(),
				text = description,
				style = MaterialTheme.typography.bodySmall,
				color = greySecondary4
			)
		}
		
		Row(
			modifier = modifier
				.height(IntrinsicSize.Min),
		) {
			OutlinedTextField(
				modifier = Modifier
					.weight(1f)
					.wrapContentHeight()
					.pointerHoverIcon(icon = PointerIcon.Companion.Default),
				interactionSource = source,
				shape = RoundedCornerShape(20f),
				minLines = maxLines,
				maxLines = maxLines,
				value = value,
				readOnly = readOnly,
				textStyle = MaterialTheme.typography.titleSmall.copy(color = greyPrimary1),
				onValueChange = { onValueChange(it) },
				placeholder = {
					Text(
						modifier = Modifier
							.wrapContentHeight(),
						text = placeholder,
						style = MaterialTheme.typography.titleSmall,
						color = greyTertiary1
					)
				},
				colors = OutlinedTextFieldDefaults.colors(
					unfocusedContainerColor = surfaceColor,
					unfocusedBorderColor = greyTertiary1,
					unfocusedPlaceholderColor = greyTertiary1,
					focusedContainerColor = surfaceColor,
					focusedBorderColor = secondaryColor1,
					cursorColor = secondaryColor1,
					selectionColors = TextSelectionColors(
						handleColor = secondaryColor1,
						backgroundColor = secondaryColor2Trans1
					)
				),
				keyboardOptions = keyboardOptions?.copy(
					imeAction = if (actions == ImeActions.NEXT) ImeAction.Next else ImeAction.Done
				) ?: KeyboardOptions.Default.copy(
					imeAction = if (actions == ImeActions.NEXT) ImeAction.Next else ImeAction.Done
				)
			)
			
			if (trailing != null) {
				Box(
					modifier = Modifier
						.fillMaxHeight()
						.aspectRatio(0.7f)
						.clip(RoundedCornerShape(20f))
						.background(secondaryColor1),
					contentAlignment = Alignment.Center
				) {
					Text(
						modifier = Modifier,
						text = trailing,
						style = MaterialTheme.typography.bodyLarge,
						color = primaryColor3
					)
				}
			}
		}
		
		if (errorLabel.isNotEmpty()) {
			Text(
				modifier = Modifier
					.wrapContentHeight()
					.padding(),
				text = errorLabel,
				style = MaterialTheme.typography.bodySmall,
				color = dangerColor
			)
		}
	}
}

@Preview
@Composable
private fun CustomTextFieldPreview() {
	CustomTextField(
		value = "",
		onValueChange = {},
		label = "Label",
		mandatoryField = true,
		placeholder = "Placeholder",
		trailing = "KG",
		modifier = Modifier
			.fillMaxWidth()
	)
}

enum class ImeActions{
	NEXT, Done
}