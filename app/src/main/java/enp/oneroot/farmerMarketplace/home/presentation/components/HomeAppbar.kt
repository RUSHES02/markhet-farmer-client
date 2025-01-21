package enp.oneroot.farmerMarketplace.home.presentation.components

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.BuildConfig
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun HomeAppbar(
	name: String,
	toNotifications: () -> Unit,
) {
	var farmerName by remember(name) {
		mutableStateOf(name)
	}
	val mixPanel: MixpanelAPI = koinInject()
	LaunchedEffect(name) {
		farmerName = name
		Log.d("getFarmerDetails", name)
	}
	val context = LocalContext.current
	Row(
		modifier = Modifier
			.fillMaxWidth()
			.background(surfaceColor)
			.statusBarsPadding()
			.padding(16.dp)
			.height(IntrinsicSize.Min),
		verticalAlignment = Alignment.CenterVertically
	) {
		Text(
			text = stringResource(R.string.hello, farmerName),
			style = MaterialTheme.typography.headlineSmall,
			color = greyPrimary1,
		)
		
		Spacer(modifier = Modifier.weight(1f))
		IconButton(
			onClick = {
				val dialIntent = Intent(Intent.ACTION_DIAL).apply {
					data = Uri.parse("tel:${BuildConfig.CUS_SER}")
				}
				context.startActivity(dialIntent)
				mixPanel.track("CustomerService", JSONObject().apply {
					put("source", "Home")
				})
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