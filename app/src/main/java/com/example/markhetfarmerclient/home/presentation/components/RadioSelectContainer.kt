package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.ui.theme.colorTransparent
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greySecondary1
import com.example.markhetfarmerclient.ui.theme.primaryColor3
import com.example.markhetfarmerclient.ui.theme.secondaryColor1

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RadioSelectContainer(
	label: String,
	mandatoryField: Boolean = false,
	error: String = "",
	options: List<String>,
	selectedIndex: Int? = null,
	onOptionSelected: (Int) -> Unit
) {
//	var selectedOption by remember {
//		mutableStateOf(options[selectedIndex])
//	}
	val errorLabel by remember(error) {
		mutableStateOf(error)
	}
	
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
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
		
		FlowRow(
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalArrangement = Arrangement.spacedBy(4.dp)
		) {
			options.forEachIndexed {i, option ->
				RadioChip(
					text = option,
					selected = selectedIndex == i,
					onSelected = {
						onOptionSelected(i)
					}
				)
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

@Composable
fun RadioChip(
	text: String,
	selected: Boolean,
	onSelected: () -> Unit,
) {
	var isSelected by remember(selected) {
		mutableStateOf(selected)
	}
	val bgColor = if (isSelected) secondaryColor1
	else colorTransparent
	val textColor = if (isSelected) primaryColor3
	else secondaryColor1
	Text(
		modifier = Modifier
			.clip(RoundedCornerShape(20f))
			.clickable{
				onSelected()
			}
			.border(
				color = secondaryColor1,
				width = 1.dp,
				shape = RoundedCornerShape(20f))
			.background(bgColor)
			.padding(
				vertical = 8.dp,
				horizontal = 16.dp
			),
		text = text,
		style = MaterialTheme.typography.bodySmall,
		color = textColor
	)
}

@Preview
@Composable
private fun RadioSelectContainerPreview() {
	RadioSelectContainer(
		label = "Have you already harvested?*",
		mandatoryField = true,
		options = listOf("Yes", "No"),
		onOptionSelected = {  },
		selectedIndex = 0
	)
}