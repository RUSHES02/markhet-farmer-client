package com.example.markhetfarmerclient.core.presentation.components

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.ui.theme.dangerColor
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.greySecondary1
import com.example.markhetfarmerclient.ui.theme.greyTertiary1
import com.example.markhetfarmerclient.ui.theme.primaryColor3
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.ui.theme.secondaryColor2
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans1

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomDropDown(
	modifier: Modifier = Modifier,
	label: String,
	mandatoryField: Boolean = false,
	error: String = "",
	placeholder: String? = null,
	menuList: List<String>,
	search: Boolean = false,
	readOnly: Boolean = false,
	value: String = "",
	onValueChange: (String) -> Unit,
) {
	var menuExpanded by remember { mutableStateOf(false) }
	var textFieldValue by remember { mutableStateOf(value) } // Manage user input locally
	var isInitialLaunch by remember { mutableStateOf(true) }
	
	LaunchedEffect (textFieldValue) {
		isInitialLaunch = false
	}
	val filteredMenuList = if (isInitialLaunch) menuList else
		menuList.filter {
		it.contains(textFieldValue, ignoreCase = true) // Filter based on user input
	}
	val errorLabel by remember(error) {
		mutableStateOf(error)
	}
	
	Log.d("CustomDropDown", "completeList: $menuList")
	Column(
		modifier = modifier,
		verticalArrangement = Arrangement.spacedBy(8.dp),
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
		
		ExposedDropdownMenuBox(
			expanded = menuExpanded,
			onExpandedChange = {
				if (!readOnly) {
					menuExpanded = it
				}
			},
			modifier = Modifier
				.fillMaxWidth()
				.wrapContentHeight()
		) {
			Column {
				OutlinedTextField(
					readOnly = readOnly,
					modifier = Modifier
						.menuAnchor()
						.fillMaxWidth()
						.wrapContentHeight(),
					shape = RoundedCornerShape(20f),
					maxLines = 1,
					singleLine = true,
					value = textFieldValue, // Bind to local state
					onValueChange = { newValue ->
						textFieldValue = newValue
						onValueChange(newValue) // Send value to parent composable
						menuExpanded = true // Open the dropdown while typing
					},
					textStyle = MaterialTheme.typography.titleSmall.copy(color = greyPrimary1),
					placeholder = {
						if (placeholder != null) {
							Text(
								modifier = Modifier
									.wrapContentHeight(),
								text = placeholder,
								style = MaterialTheme.typography.titleSmall,
								color = greyTertiary1
							)
						}
					},
					colors = OutlinedTextFieldDefaults.colors(
						unfocusedContainerColor = primaryColor3,
						unfocusedBorderColor = greyTertiary1,
						unfocusedPlaceholderColor = greyTertiary1,
						focusedContainerColor = primaryColor3,
						focusedBorderColor = secondaryColor1,
						cursorColor = secondaryColor1,
						selectionColors = TextSelectionColors(
							handleColor = secondaryColor1,
							backgroundColor = secondaryColor2Trans1
						)
					
					),
					trailingIcon = {
						Icon(
							modifier = Modifier.scale(0.7f),
							imageVector = if (menuExpanded) Icons.Outlined.KeyboardArrowUp else Icons.Outlined.KeyboardArrowDown,
							contentDescription = "Toggle Dropdown",
							tint = Color.Black
						)
					}
				)
				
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
			
			ExposedDropdownMenu(
				modifier = Modifier
					.background(Color.White)
					.border(1.dp, secondaryColor2, RoundedCornerShape(20f)),
				expanded = menuExpanded,
				onDismissRequest = { menuExpanded = false }
			) {
				val list = if (search) filteredMenuList else menuList
				Column(
					modifier = Modifier
						.background(Color.White)
						.fillMaxWidth()
						.heightIn(max = 200.dp)  // Limit the maximum height of the dropdown
						.verticalScroll(rememberScrollState()) // Make it scrollable
				) {
					list.forEach { option ->
						DropdownMenuItem(
							text = {
								Text(
									text = option,
									color = greySecondary1,
									style = MaterialTheme.typography.titleSmall,
									maxLines = 1,
									overflow = TextOverflow.Ellipsis
								)
							},
							onClick = {
								textFieldValue = option
								menuExpanded = false
								onValueChange(option)
							},
							modifier = Modifier
								.background(Color.White)
								.fillMaxWidth()
						)
					}
				}
			}
		}
	}
}

@Preview
@Composable
private fun CustomDropDownPreview(){
	CustomDropDown(
		label = "Gender",
		placeholder = "Name",
		value = "",
		menuList = listOf("Male", "Female")
	) {}
}