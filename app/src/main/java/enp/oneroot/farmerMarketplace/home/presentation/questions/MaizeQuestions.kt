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
import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import enp.oneroot.farmerMarketplace.crops.domain.modal.SuperCrop
import enp.oneroot.farmerMarketplace.home.presentation.components.RadioSelectContainer
import enp.oneroot.farmerMarketplace.ui.theme.greyPrimary1

@Composable
fun MaizeQuestionContainer(
    maize: Maize,
    updateCrop: (SuperCrop) -> Unit
){
    var maizeObject by remember {
        mutableStateOf(maize)
    }

    Box(

    ){
        MaizeStep1Questions(
            onSubmit = { quantity, variety, dryIt, price, moisture ->
                val isKnownVariety = MaizeOptions.varietyList.contains(variety)
                maizeObject = maizeObject.copy(
                    quantity = quantity.toFloat(),
                    variety = if (isKnownVariety) variety else null,
                    willYouDryIt = dryIt,
                    price = if (price == 0) null else price,
                    otherVarietySelected = !isKnownVariety,
                    otherVarietyName = if (isKnownVariety) null else variety,
                    moisturePercent = if (moisture == 0f) null else moisture
                )
                updateCrop(maizeObject)
            },
            maize = maizeObject
        )
    }
}

@Composable
private fun MaizeStep1Questions(
    onSubmit: (Int, String, Boolean, Int, Float) -> Unit,
    maize: Maize,
){
    val context = LocalContext.current
    var maizeQuantity by remember {
        mutableStateOf(if(maize.quantity == null) "" else maize.quantity.toString())
    }
    var errorQuantity by remember {
        mutableStateOf("")
    }

    var maizeVariety by remember {
        mutableStateOf(if(maize.variety == null) "" else maize.variety)
    }
    var errorVariety by remember {
        mutableStateOf("")
    }

    val dryItOptions = listOf(
        stringResource(R.string.yes), stringResource(R.string.no)
    )
    var dryIt by remember {
        mutableIntStateOf(
            if (maize.willYouDryIt == null) -1 else
            if (maize.willYouDryIt) 0 else 1
        )
    }
    var errorDryIt by remember {
        mutableStateOf("")
    }

    var maizeMoisture by remember {
        mutableStateOf(if(maize.moisturePercent == null) "" else maize.moisturePercent.toString())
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
            menuList = MaizeOptions.varietyList,
            error = errorVariety,
            value = maizeVariety,
            placeholder = stringResource(R.string.variety_ph),
            onValueChange = {
                maizeVariety = it
            },
        )

        RadioSelectContainer(
            label = stringResource(R.string.will_you_dry_it),
            mandatoryField = true,
            options = dryItOptions,
            selectedIndex = if (dryIt >= 0) dryIt else null,
            onOptionSelected = {
                dryIt = it
            },
            error = errorDryIt
        )

        CustomTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = maizeMoisture,
            onValueChange = {
                maizeMoisture = it
            },
            label = stringResource(R.string.moisture_label),
            trailingText = "%",
            placeholder = stringResource(R.string.moisture_pc),
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number
            ),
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
                errorDryIt = if (dryIt < 0) context.getString(R.string.no_days_error) else ""
                if (errorQuantity.isEmpty() && errorVariety.isEmpty() && errorDryIt.isEmpty()){
                    onSubmit(
                        maizeQuantity.toIntOrNull() ?: 0,
                        maizeVariety,
                        dryIt == 0,
                        if (price.isEmpty()) 0 else price.toInt(),
                        maizeMoisture.toFloatOrNull() ?: 0f
                    )
                }
            }
        )
    }
}

@Preview
@Composable
private fun MaizeStep1QuestionsPreview() {
    MaizeStep1Questions(
        onSubmit = { a,b,c,d, e -> },
        maize = Maize(
            cropId = "TODO()"
        )
    )
}