package com.example.markhetfarmerclient.mainContainer.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.markhetfarmerclient.core.presentation.navigation.AppNavGraph
import com.example.markhetfarmerclient.mainContainer.BottomNavContainer
import kotlinx.serialization.Serializable

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
fun NavGraphBuilder.appNavGraph(
	navHostController: NavHostController,
){
	navigation<AppNavGraph>(
		startDestination = MainContainer
	){
		
		composable<MainContainer> {
			BottomNavContainer(parentNavHost = navHostController)
		}
	}
}


@Serializable
object BottomNavGraph

@Serializable
object MainContainer