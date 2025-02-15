package enp.oneroot.farmerMarketplace.spalsh.presentation

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.farmerMarketplace.core.presentation.navigation.SplashScreen
import enp.oneroot.farmerMarketplace.spalsh.presentation.state.VerifyTokenState

@Composable
fun SplashScreen(
	verifyTokenState: VerifyTokenState,
	clearStorage: () -> Unit,
	navController: NavController
) {
	val context = LocalContext.current
	LaunchedEffect(verifyTokenState) {
		if (!verifyTokenState.loading) {
			if (verifyTokenState.success) {
				Log.d("SplashScreen", "Navigating to AppNavGraph")
				navController.navigate(AppNavGraph) {
					popUpTo(SplashScreen) { inclusive = true }
				}
			} else {
				clearStorage()
				navController.navigate(AuthenticationGraph) {
					popUpTo(SplashScreen) { inclusive = true }
				}
				Log.d("SplashScreen", "Navigating to AuthenticationGraph")
			}
		}
	}
	
	Column(
		modifier = Modifier
			.fillMaxSize(),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.Center
	) {
		Image(
			modifier = Modifier
				.fillMaxWidth(0.5f),
			painter = painterResource(R.drawable.img_markhet_farmer),
			contentDescription = "",
			contentScale = ContentScale.Crop
		)
	}
}