package enp.oneroot.farmerMarketplace.home.presentation.components

import android.content.Intent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.BuildConfig
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary3
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import kotlinx.coroutines.delay
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun HomeAppbar(
	name: String,
	toMarketPrices: () -> Unit,
	showMarketPrices: Boolean = true,
) {
	var farmerName by remember(name) {
		mutableStateOf(name)
	}
	val mixPanel: MixpanelAPI = koinInject()
	LaunchedEffect(name) {
		farmerName = name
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
		Column(
			verticalArrangement = Arrangement.spacedBy(4.dp)
		) {
			Text(
				text = stringResource(R.string.hello, farmerName),
				style = MaterialTheme.typography.headlineSmall,
				color = greyPrimary1,
			)
			if (showMarketPrices) {
				MarketPrices(
					onClick = {
						toMarketPrices()
					}
				)
			}
		}
		
		Spacer(modifier = Modifier.weight(1f))
		IconButton(
			onClick = {
				val dialIntent = Intent(Intent.ACTION_DIAL).apply {
					data = "tel:${BuildConfig.CUS_SER}".toUri()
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


@Composable
private fun MarketPrices(
	onClick: () -> Unit,
){
	var alpha by remember { mutableFloatStateOf(1f) } // Controls transparency
	val animatedAlpha by animateFloatAsState(
		targetValue = alpha,
		animationSpec = infiniteRepeatable(
			animation = tween(durationMillis = 500, easing = LinearEasing),
			repeatMode = RepeatMode.Reverse
		), label = "Flashing Alpha"
	)
	
	LaunchedEffect(Unit) {
		while (true) {
			alpha = if (alpha == 1f) 0.3f else 1f // Switch between full and dim brightness
			delay(500) // Adjust speed of blinking
		}
	}
	Row(
		modifier = Modifier
			.clip(RoundedCornerShape(20f))
			.background(secondaryColor2Trans1)
			.clickable {
				onClick()
			}
			.border(
				width = 1.dp,
				color = secondaryColor2Trans2,
				shape = RoundedCornerShape(20f)
			)
			.padding(8.dp)
			.graphicsLayer(alpha = animatedAlpha),
		horizontalArrangement = Arrangement.spacedBy(4.dp),
		verticalAlignment = Alignment.CenterVertically
	) {
		Image(
			modifier = Modifier
				.size(20.dp),
			painter = painterResource(R.drawable.ic_rupees),
			contentDescription = "Rupees",
			contentScale = ContentScale.Fit,
		)
		
		Text(
			text = stringResource(R.string.market_prices),
			style = MaterialTheme.typography.titleLarge,
			color = greyPrimary3,
		)
		
		Icon(
			modifier = Modifier
				.size(10.dp),
			imageVector = ImageVector.vectorResource(R.drawable.ic_arrow_right),
			contentDescription = "Right Arrow",
		)
	}
}

@Preview
@Composable
private fun HomeAppbarPreview() {
	HomeAppbar(
		name = "Abhijaan",
		toMarketPrices = {},
	)
}