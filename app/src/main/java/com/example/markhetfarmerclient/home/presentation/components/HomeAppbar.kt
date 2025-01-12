package com.example.markhetfarmerclient.home.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun HomeAppbar(
	name: String,
	toNotifications: () -> Unit,
) {
	Row(
		modifier = Modifier
			.fillMaxWidth()
			.background(surfaceColor)
			.padding(16.dp)
			.height(IntrinsicSize.Min),
		verticalAlignment = Alignment.CenterVertically
	) {
		Text(
			text = "Hello $name",
			style = MaterialTheme.typography.headlineSmall,
			color = greyPrimary1,
		)
		
		Spacer(modifier = Modifier.weight(1f))
		IconButton(
			onClick = {
				toNotifications()
			}
		) {
			Icon(
				modifier = Modifier
					.fillMaxHeight(),
				imageVector = ImageVector.vectorResource(R.drawable.ic_notification),
				contentDescription = "Customer Support",
				tint = secondaryColor1,
			)
		}
	}
}

@Preview
@Composable
private fun HomeAppbarPreview() {
	HomeAppbar(
		name = "Abhijaan",
		toNotifications = {},
	)
}