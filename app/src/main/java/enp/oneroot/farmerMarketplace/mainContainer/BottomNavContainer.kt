package enp.oneroot.farmerMarketplace.mainContainer

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import enp.oneroot.farmerMarketplace.bookings.presentation.navigation.bookingsNavGraph
import enp.oneroot.farmerMarketplace.calls.presentation.navigation.callNavGraph
import enp.oneroot.farmerMarketplace.home.presentation.navigation.homeNavGraph
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.BottomNavScreens
import enp.oneroot.farmerMarketplace.mainContainer.presentation.navigation.HomeNavGraph
import enp.oneroot.farmerMarketplace.profile.presentation.navigation.profileNavGraph
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.greySecondary2
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor1
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.data.fcm.NotificationRoutes
import enp.oneroot.farmerMarketplace.core.domain.CropTypes

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun BottomNavContainer(
	parentNavHost: NavHostController,
	buyerId: String? = null,
	notificationRoute: NotificationRoutes? = null,
	rth: CropTypes? = null
){
	
	val context = LocalContext.current
	fun getTabName(name: String): String{
		return when (name){
			"Home" -> context.getString(R.string.home)
			"Calls" -> context.getString(R.string.calls)
			"Bookings" -> context.getString(R.string.bookings)
			"Me" -> context.getString(R.string.me)
			else -> ""
		}
	}
	
	val bottomNavScreenList = listOf(
		BottomNavScreens.Home,
		BottomNavScreens.Calls,
		BottomNavScreens.Bookings,
		BottomNavScreens.Profile
	)
	val navController = rememberNavController()
	var navBarVisible by remember { mutableStateOf(true) }

	Scaffold(
		bottomBar = {
			if (navBarVisible) {
				NavigationBar(
					modifier = Modifier
						.fillMaxWidth()
						.shadow(
							elevation = 10.dp,
							clip = true,
							ambientColor = greyPrimary1
						),
					containerColor = surfaceColor,
				) {
					val entry by navController.currentBackStackEntryAsState()
					val currentDestination = entry?.destination
					bottomNavScreenList.forEachIndexed { index, screen ->
						val isSelected =
							currentDestination?.hierarchy?.any { it.route == screen.route::class.qualifiedName } == true
						NavigationBarItem(
							selected = isSelected,
							onClick = {
								navController.navigate(screen.route) {
									popUpTo(navController.graph.findStartDestination().id) {
										saveState = true
									}
									launchSingleTop = true
									restoreState = true
								}
							},
							icon = {
								Icon(
									imageVector = ImageVector.vectorResource(if (isSelected) screen.selectedIcon else screen.unselectedIcon),
									contentDescription = screen.name
								)
							},
							label = {
								Text(
									text = getTabName(screen.name),
									style = MaterialTheme.typography.titleSmall,
									fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
								)
							},
							colors = NavigationBarItemDefaults.colors(
								selectedIconColor = secondaryColor1,
								unselectedIconColor = greySecondary2,
								selectedTextColor = secondaryColor1,
								unselectedTextColor = greySecondary2,
								indicatorColor = surfaceColor
							)
						)
					}
				}
			}
		}
	){ innerPadding ->
		Box (
			modifier = Modifier
				.padding(bottom = innerPadding.calculateBottomPadding())
		){
			LaunchedEffect(navController) {
				when (notificationRoute) {
					NotificationRoutes.HOME -> {
					}
					NotificationRoutes.CALLS -> {
						navController.navigate(bottomNavScreenList[1].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					}

					NotificationRoutes.BOOKINGS -> {
						navController.navigate(bottomNavScreenList[2].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					}
					NotificationRoutes.PROFILE -> {
						navController.navigate(bottomNavScreenList[3].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					}
					NotificationRoutes.PRICE -> {
					}
					null -> {}
				}
			}

			NavHost(
				modifier = Modifier,
				navController = navController,
				startDestination = HomeNavGraph
			) {
				homeNavGraph(
					navController = navController,
					buyerId = buyerId,
					notificationRoute = notificationRoute,
					rth = rth,
					showBottomBar = {
						navBarVisible = it
					}
				)
				callNavGraph(
					navController = navController,
					notificationRoute = notificationRoute,
				)
				bookingsNavGraph(
					navHostController = navController,
					notificationRoute = notificationRoute,
				)
				profileNavGraph(
					navController = navController,
					parentNavHost = parentNavHost,
					notificationRoute = notificationRoute,
					toBookings = {
						navController.navigate(bottomNavScreenList[2].route) {
							popUpTo(navController.graph.findStartDestination().id) {
								saveState = true
							}
							launchSingleTop = true
							restoreState = true
						}
					}
				)
			}
		}
	}
}