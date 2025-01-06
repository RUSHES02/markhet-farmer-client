package com.example.markhetfarmerclient.home.presentation.navigation

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.core.presentation.navigation.sharedViewModel
import com.example.markhetfarmerclient.home.presentation.HomeScreen
import com.example.markhetfarmerclient.home.presentation.viewModel.HomeViewModel
import com.example.markhetfarmerclient.mainContainer.presentation.navigation.HomeNavGraph
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.homeNavGraph(
	navController: NavHostController
)  {
	navigation<HomeNavGraph>(
		startDestination = HomeScreen,
	){
		composable<HomeScreen> { entry ->
			val homeViewModel: HomeViewModel = entry.sharedViewModel<HomeViewModel>(navController)
			val farmerDetails = homeViewModel.farmerFlow.value
			LaunchedEffect(farmerDetails) {
				Log.d("HomeNavGraph", "homeNavGraph: $farmerDetails")
			}
			HomeScreen()
		}
	}
}

@Serializable
object HomeScreen
