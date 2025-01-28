package enp.oneroot.farmerMarketplace.mainContainer.presentation.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import enp.oneroot.farmerMarketplace.mainContainer.presentation.components.NavigationIcon
import enp.oneroot.farmerMarketplace.mainContainer.presentation.modals.IconItem
import enp.oneroot.farmerMarketplace.ui.theme.primaryColor

@Composable
fun BottomNavBar (
	navController: NavController,
	modifier: Modifier = Modifier,
	itemList: List<IconItem>,
	selectedIndex: Int = 0,
) {
	NavigationBar (
		modifier = modifier,
		containerColor = primaryColor
	) {
		itemList.forEachIndexed{index, item ->
			NavigationBarItem(
				selected = (selectedIndex == index),
				onClick = { item.onClick() },
				colors = NavigationBarItemDefaults.colors(
					selectedIconColor = primaryColor,
					indicatorColor = primaryColor
				),
				icon = {
					NavigationIcon(
						icon = item,
						selected = (selectedIndex == index),
						onClick = {
							item.onClick()
						}
					)
				}
			)
		}
	}
}