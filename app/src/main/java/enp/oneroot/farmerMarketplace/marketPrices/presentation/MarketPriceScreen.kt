package enp.oneroot.farmerMarketplace.marketPrices.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.clevertap.android.sdk.CleverTapAPI
import com.mixpanel.android.mpmetrics.MixpanelAPI
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.CropsTabLayout
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomAppBar
import enp.oneroot.farmerMarketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.home.presentation.state.GetCropListState
import enp.oneroot.farmerMarketplace.marketPrices.presentation.components.MarketHolder
import enp.oneroot.farmerMarketplace.marketPrices.presentation.mapper.toMarketUi
import enp.oneroot.farmerMarketplace.marketPrices.presentation.state.MarketPriceState
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor
import org.json.JSONObject
import org.koin.compose.koinInject

@Composable
fun MarketPriceScreen(
	savedCropListState: GetCropListState,
	getMarketPrice: (CropTypes) -> Unit,
	marketPriceState: MarketPriceState,
	onBackClick: () -> Unit,
) {
	val mixPanel: MixpanelAPI = koinInject()
	val cleverTap: CleverTapAPI = koinInject()
	
	val context = LocalContext.current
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
	LaunchedEffect(selectedTab) {
		if (selectedTab.cropType != null) {
			if (savedCropListState.cropList.isEmpty()) return@LaunchedEffect
			mixPanel.track("MarketPricePage", JSONObject().apply {
				put("crop", selectedTab.cropType)
			})
			cleverTap.pushEvent("MarketPricePage", mapOf(
				"Identity" to "FARMER",
				"crop" to selectedTab.cropType
			))
			getMarketPrice(selectedTab.cropType!!)
		}
	}
	
	val marketList by remember(marketPriceState) {
		mutableStateOf(marketPriceState.marketList)
	}
	
	LaunchedEffect(marketPriceState) {
		isLoading = marketPriceState.loading
	}
	Scaffold(
		topBar = {
			CustomAppBar(
				title = "Market Price",
				onBackClick = {
					onBackClick()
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
				if (!marketList.isEmpty() && !marketPriceState.loading) {
					LazyColumn(
						modifier = Modifier
							.fillMaxWidth()
							.padding(16.dp),
						verticalArrangement = Arrangement.spacedBy(16.dp),
						horizontalAlignment = Alignment.CenterHorizontally
					) {
						items(marketList.size) {
							MarketHolder(
								cropType = selectedTab.cropType!!,
								marketUi = marketList[it].toMarketUi(context),
							)
						}
					}
				}
			}
			
			LoadingOverlay(isLoading)
		}
	}
}

@Preview
@Composable
private fun MarketPriceScreenPreview(){
	MarketPriceScreen(
		savedCropListState = GetCropListState(),
		getMarketPrice = TODO(),
		marketPriceState = TODO(),
		onBackClick = TODO(),
	)
}