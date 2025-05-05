package enp.oneroot.farmerMarketplace.home.presentation

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.authentication.presentation.components.CropTile
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.components.ButtonType
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomAppBar
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.core.presentation.components.LoadingOverlay
import enp.oneroot.farmerMarketplace.core.presentation.components.NumController
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper
import enp.oneroot.farmerMarketplace.ui.theme.dangerColor
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1
import enp.oneroot.farmerMarketplace.ui.theme.secondaryColor2Trans2
import enp.oneroot.farmerMarketplace.ui.theme.surfaceColor

@Composable
fun RthCheckScreen(
    cropType: CropTypes,
    rthInDays: (Int) -> Unit,
    onBackClick: () -> Unit,
    isLoading: Boolean = false
) {
    val context = LocalContext.current
    var isReadyToHarvest by remember() {
        mutableStateOf(true)
    }
    var readyInDays by remember {
        mutableIntStateOf(0)
    }
    var errorDays by remember {
        mutableStateOf("")
    }
    var isLoading by remember(isLoading) {
        mutableStateOf(isLoading)
    }

    Scaffold(
        topBar = {
            CustomAppBar(
                title = "",
                onBackClick = {
                    onBackClick()
                }
            )
        }
    ) { innerPadding ->
        Box {
            Column(
                modifier = Modifier
                    .background(surfaceColor)
                    .padding(top = innerPadding.calculateTopPadding())
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CropTile(
                    onClick = {},
                    name = CropHelper.getCropName(cropType),
                )

                Text(
                    text = stringResource(
                        R.string.is_your_harvest_ready_today,
                        CropHelper.getCropName(cropType)
                    ),
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                    color = greyPrimary1
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    CustomButton(
                        text = stringResource(R.string.no),
                        onClick = {
                            isReadyToHarvest = false
                        },
                        buttonType = ButtonType.SECONDARY,
                        modifier = Modifier
                            .weight(1f)
                    )

                    CustomButton(
                        text = stringResource(R.string.yes),
                        onClick = {
                            isReadyToHarvest = true
                            errorDays = if (isReadyToHarvest == false && readyInDays == 0) context.getString(R.string.no_days_error) else ""
                            if (errorDays.isEmpty()){
                                rthInDays(
                                    readyInDays
                                )
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                    )
                }

                if (!isReadyToHarvest) {
                    NumController(
                        modifier = Modifier
                            .fillMaxWidth(),
                        value = readyInDays,
                        onValueChange = {
                            readyInDays = it
                        },
                    )
                    if (errorDays.isNotEmpty()) {
                        Text(
                            modifier = Modifier
                                .wrapContentHeight()
                                .padding(),
                            text = errorDays,
                            style = MaterialTheme.typography.bodySmall,
                            color = dangerColor
                        )
                    }

                    CustomButton(
                        modifier = Modifier
                            .fillMaxWidth(),
                        text = stringResource(R.string.confirm),
                        onClick = {
                            errorDays = if (isReadyToHarvest == false && readyInDays == 0) context.getString(R.string.no_days_error) else ""
                            if (errorDays.isEmpty()){
                                rthInDays(
                                    readyInDays
                                )
                            }
                        }
                    )
                }
            }

            LoadingOverlay(isLoading = isLoading)
        }
    }
}

@Preview
@Composable
private fun RthCheckScreenPreview(){
    RthCheckScreen(
        cropType = CropTypes.TENDER_COCONUT,
        rthInDays = {  },
        onBackClick = {  },
    )
}