package enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import androidx.navigation.toRoute
import enp.oneroot.farmerMarketplace.core.presentation.navigation.AppNavGraph
import enp.oneroot.farmerMarketplace.mainContainer.BottomNavContainer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.appNavGraph(
	navHostController: NavHostController,
){
	navigation<AppNavGraph>(
		startDestination = MainContainer()
	){
		
		composable<MainContainer>(
			deepLinks = listOf(
				navDeepLink<MainContainer>(
					basePath = "https://oneroot.farm/farmer/price/{price_id}",
				),
				navDeepLink<MainContainer>(
					basePath = "https://oneroot.farm/farmer/buyer/{buyer_id}",
				)
			),
		){
			Log.d("AppNavGraph", "DeepLink ${it.toRoute<MainContainer>()}")
			val args = it.toRoute<MainContainer>()
			BottomNavContainer(
				parentNavHost = navHostController,
				priceId = args.priceId,
				buyerId = args.buyerId
			)
		}
	}
}


@Serializable
object BottomNavGraph

@Serializable
data class MainContainer(
	@SerialName("price_id")
	val priceId: String? = null,
	@SerialName("buyer_id")
	val buyerId: String? = null
)
