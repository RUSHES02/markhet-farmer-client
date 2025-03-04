package enp.oneroot.farmerMarketplace.marketPrices.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.core.presentation.components.CropsTabLayout
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomAppBar
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropListState
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor

@Composable
fun MarketPriceScreen(
	savedCropListState: GetCropListState,
) {
	var selectedTab by remember {
		mutableStateOf(savedCropListState.cropList.firstOrNull() ?: Crop())
	}
	var isLoading by remember {
		mutableStateOf(true)
	}
	LaunchedEffect(savedCropListState.cropList.size) {
		if (savedCropListState.loading){
			isLoading = true
		}else {
			isLoading = false
			selectedTab = savedCropListState.cropList.firstOrNull() ?: Crop()
		}
	}
	
	Scaffold(
		topBar = {
			CustomAppBar(
				title = "Market Price",
				onBackClick = {
				
				}
			)
		}
	) { innerPadding ->
		Box{
			Column(
				modifier = Modifier
					.background(surfaceColor)
					.padding(innerPadding)
					.fillMaxSize(),
				verticalArrangement = Arrangement.spacedBy(16.dp),
				horizontalAlignment = Alignment.CenterHorizontally
			){
				if (!savedCropListState.loading) {
					CropsTabLayout(
						modifier = Modifier
							.fillMaxWidth(),
						cropList = savedCropListState.cropList,
						onClick = {
							selectedTab = it
						},
					)
				}
				
				
			}
		}
	}
}

@Preview
@Composable
private fun MarketPriceScreenPreview(){
	MarketPriceScreen(
		savedCropListState = GetCropListState()
	)
}