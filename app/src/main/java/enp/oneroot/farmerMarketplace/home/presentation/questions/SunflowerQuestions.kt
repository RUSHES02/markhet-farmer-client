package enp.oneroot.farmerMarketplace.home.presentation.questions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomButton
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomDropDown
import enp.oneroot.farmerMarketplace.core.presentation.components.CustomTextField
import enp.oneroot.farmerMarketplace.crops.domain.MaizeOptions
import enp.oneroot.farmerMarketplace.crops.domain.SunflowerOptions
import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import enp.oneroot.farmerMarketplace.crops.domain.modal.Sunflower
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.presentation.components.RadioSelectContainer
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1

@Composable
fun SunflowerQuestionContainer(
    sunflower: Sunflower,
    updateCrop: (SuperCrop) -> Unit
){
    var sunflowerObject by remember {
        mutableStateOf(sunflower)
    }

    Box(

    ){
        SunflowerStep1Questions(
            onSubmit = { quantity, variety, price ->
                val isKnownVariety = SunflowerOptions.varietyList.contains(variety)
                sunflowerObject = sunflowerObject.copy(
                    quantity = quantity.toFloat(),
                    variety = if (isKnownVariety) variety else null,
                    price = price.takeIf { it != 0 },
                    otherVarietySelected = !isKnownVariety,
                    otherVarietyName = if (isKnownVariety) null else variety
                )
                updateCrop(sunflowerObject)
            },
            sunflower = sunflowerObject
        )
    }
}

@Composable
private fun SunflowerStep1Questions(
    onSubmit: (Int, String, Int) -> Unit,
    sunflower: Sunflower,
){
    val context = LocalContext.current
    var maizeQuantity by remember {
        mutableStateOf(if(sunflower.quantity == null) "" else sunflower.quantity.toString())
    }
    var errorQuantity by remember {
        mutableStateOf("")
    }

    var maizeVariety by remember {
        mutableStateOf(if(sunflower.variety == null) "" else sunflower.variety)
    }
    var errorVariety by remember {
        mutableStateOf("")
    }

    var price by remember {
        mutableStateOf("")
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = stringResource(R.string.basic_harvest_info),
            style = MaterialTheme.typography.headlineLarge,
            color = greyPrimary1
        )

        CustomTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = maizeQuantity,
            onValueChange = {
                maizeQuantity = it
            },
            error = errorQuantity,
            mandatoryField = true,
            label = stringResource(R.string.quantity),
            placeholder = stringResource(R.string.notrees_ph),
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            ),
            trailingText = "Quintals"
        )

        CustomDropDown(
            modifier = Modifier
                .fillMaxWidth(),
            mandatoryField = true,
            label = stringResource(R.string.variety_label),
            menuList = SunflowerOptions.varietyList,
            error = errorVariety,
            value = maizeVariety,
            placeholder = stringResource(R.string.variety_ph),
            onValueChange = {
                maizeVariety = it
            },
        )

        CustomTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = price,
            onValueChange = {
                price = it
            },
            label = stringResource(R.string.exp_price_label),
            placeholder = stringResource(R.string.price_ph),
            leadingText = "₹",
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            ),
            trailingText = "Quintals"
        )

        CustomButton(
            modifier = Modifier
                .fillMaxWidth(),
            text = stringResource(R.string.submit),
            onClick = {
                errorQuantity = if (maizeQuantity.isEmpty()) context.getString(R.string.notress_error) else ""
                errorVariety = if (maizeVariety.isEmpty()) context.getString(R.string.variety_error) else ""
                if (errorQuantity.isEmpty() && errorVariety.isEmpty()){
                    onSubmit(
                        maizeQuantity.toIntOrNull() ?: 0,
                        maizeVariety,
                        if (price.isEmpty()) 0 else price.toInt()
                    )
                }
            }
        )
    }
}

@Preview
@Composable
private fun MaizeStep1QuestionsPreview() {
    SunflowerStep1Questions(
        onSubmit = { a,b,c -> },
        sunflower = Sunflower(
            cropId = "TODO()"
        )
    )
}