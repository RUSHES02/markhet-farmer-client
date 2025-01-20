package com.example.markhetfarmerclient.home.presentation.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.markhetfarmerclient.ui.theme.greyPrimary1
import com.example.markhetfarmerclient.ui.theme.secondaryColor1
import com.example.markhetfarmerclient.R
import com.example.markhetfarmerclient.ui.theme.secondaryColor2Trans1
import com.example.markhetfarmerclient.ui.theme.surfaceColor

@Composable
fun HomeAppbar(
	name: String,
	toNotifications: () -> Unit,
) {
	val context = LocalContext.current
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
				val dialIntent = Intent(Intent.ACTION_DIAL).apply {
//					data = Uri.parse("tel:${BuildConfig.CUS_SER}")
				}
				context.startActivity(dialIntent)
			},
			colors = IconButtonDefaults.iconButtonColors(
				containerColor = secondaryColor2Trans1
			)
		) {
			Icon(
				modifier = Modifier
					.size(16.dp),
				imageVector = ImageVector.vectorResource(R.drawable.ic_customer_sup),
				contentDescription = "Customer Support",
				tint = secondaryColor1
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