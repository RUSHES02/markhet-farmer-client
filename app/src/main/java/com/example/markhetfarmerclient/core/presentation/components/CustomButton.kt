package com.example.markhetfarmerclient.core.presentation.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.ui.theme.colorTransparent
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyTertiary1
import com.example.markhetfarmerclient.ui.theme.greyTertiary2
import com.example.markhetfarmerclient.ui.theme.primaryColor3
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun CustomButton(
	text: String,
	icon: Int? = null,
	onClick: () -> Unit,
	color: Color = secondaryColor1,
	buttonType: ButtonType = ButtonType.PRIMARY,
	modifier: Modifier = Modifier,
	disabled: Boolean = false
) {
	val buttonDisabled by remember {
		mutableStateOf(disabled)
	}
	val containerColor =
		if (buttonType == ButtonType.PRIMARY) {
			if (buttonDisabled) greyTertiary2
			else color
		}else {
			colorTransparent
		}
	val borderColor =
		if (buttonType == ButtonType.PRIMARY) {
			if (buttonDisabled) greyTertiary2
			else color
		}else {
			if (buttonDisabled) greyTertiary1
			else color
		}
	val contentColor =
		if (buttonType == ButtonType.PRIMARY) {
			if (buttonDisabled) greyTertiary1
			else primaryColor3
		}else {
			if (buttonDisabled) greyTertiary1
			else color
		}
	Button(
		onClick = onClick,
		modifier = modifier,
		shape = RoundedCornerShape(20f),
		colors = ButtonDefaults.buttonColors(
			containerColor = containerColor,
			contentColor = contentColor,
		),
		border = BorderStroke(1.dp, borderColor)
	) {
		Row (
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			if (icon != null) {
				Icon(
					modifier = Modifier
						.size(13.dp),
					painter = painterResource(id = icon),
					contentDescription = "Button Icon",
					tint = contentColor
				)
			}
			Text(
				text = text,
				color = contentColor,
				style = MaterialTheme.typography.labelMedium
			)
		}
	}
}

@Preview
@Composable
private fun CustomButtonPreview() {
	CustomButton(
		text = "Button",
		onClick = {},
		buttonType = ButtonType.SECONDARY,
		icon = R.drawable.ic_customer_sup,
		disabled = false,
		color = dangerColor
	)
}

enum class ButtonType {
	PRIMARY,
	SECONDARY
}