package enp.oneroot.farmerMarketplace.core.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans2

@Composable
fun NumController(
	modifier: Modifier = Modifier,
	value: Int,
	onValueChange: (Int) -> Unit,
) {
	var numValue by remember { mutableStateOf(if (value == 0) "" else value.toString()) }
	LaunchedEffect(numValue) {
		if (numValue.isEmpty()){
			onValueChange(0)
		}else {
			onValueChange(numValue.toInt())
		}
	}
	Row (
		modifier = modifier,
		horizontalArrangement = Arrangement.SpaceEvenly,
		verticalAlignment = Alignment.CenterVertically
	) {
		Icon(
			imageVector = Icons.Default.Remove,
			contentDescription = "Decrease",
			tint = greySecondary1,
			modifier = Modifier
				.clickable{
					if (numValue.toInt() > 0) {
						numValue = (numValue.toIntOrNull()?.minus(1) ?: 0).toString()
					}
				}
		)
		
		BasicTextField(
			value = if(numValue == "0") "" else numValue,
			onValueChange = {
				if (it.all { char -> char.isDigit() }) {
					numValue = it
				}else if (it.isEmpty()){
					""
				}
			},
			keyboardOptions = KeyboardOptions.Default.copy(
				keyboardType = KeyboardType.Number
			),
			cursorBrush = SolidColor(secondaryColor1),
			textStyle = MaterialTheme.typography.titleMedium.copy(color = secondaryColor1, textAlign = TextAlign.Center),
			modifier = Modifier
				.clip(RoundedCornerShape(20f))
				.background(secondaryColor2Trans2)
				.focusable()
				.padding(
					vertical = 8.dp,
					horizontal = 16.dp
				),
		)
		
		Icon(
			imageVector = Icons.Default.Add,
			contentDescription = "Increase",
			tint = greySecondary1,
			modifier = Modifier
				.clickable{
					numValue = (numValue.toIntOrNull()?.plus(1) ?: 0).toString()
				}
		)
	}
}