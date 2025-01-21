package enp.oneroot.farmerMarketplace.spalsh.presentation

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AuthenticationGraph
import enp.oneroot.farmerMarketplace.core.presentation.navigation.SplashScreen
import enp.oneroot.farmerMarketplace.spalsh.presentation.state.VerifyTokenState

@Composable
fun SplashScreen(
	verifyTokenState: VerifyTokenState,
	navController: NavController
) {
	LaunchedEffect(verifyTokenState) {
		if (!verifyTokenState.loading) {
			if (verifyTokenState.success) {
				Log.d("SplashScreen", "Navigating to AppNavGraph")
				navController.navigate(AppNavGraph) {
					popUpTo(SplashScreen) { inclusive = true }
				}
			} else {
				Log.d("SplashScreen", "Navigating to AuthenticationGraph")
				navController.navigate(AuthenticationGraph) {
					popUpTo(SplashScreen) { inclusive = true }
				}
			}
		}
	}
	
	Column(
		modifier = Modifier
			.fillMaxSize(),
		horizontalAlignment = Alignment.CenterHorizontally,
		verticalArrangement = Arrangement.Center
	) {
		Text(text = "Splash Screen")
	}
}