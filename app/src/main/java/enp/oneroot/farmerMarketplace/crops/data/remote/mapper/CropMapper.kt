package enp.oneroot.farmerMarketplace.crops.data.remote.mapper

import enp.oneroot.farmerMarketplace.authentication.data.remote.dto.CoordinatesDto
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.MaizeDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.SunflowerDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.domain.modal.Banana
import enp.oneroot.farmerMarketplace.crops.domain.modal.DryCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import enp.oneroot.farmerMarketplace.crops.domain.modal.Sunflower
import enp.oneroot.farmerMarketplace.crops.domain.modal.TenderCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Turmeric
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates

fun TenderCoconutDto.toTenderCoconut(): TenderCoconut{
	return TenderCoconut(
		cropId = id,
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		heightOfTree = heightOfTree,
		images = images ?: emptyList(),
		isReadyToHarvest = isReadyToHarvest == true,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		variety = tenderCoconutVariety,
		price = price,
		hasSpots = hasSpots,
		isVerified = isVerified == true,
		isPremium = isPremium == true,
		cropType = CropTypes.TENDER_COCONUT,
		score = score ?: 0,
		measure = measure,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinate(),
		createdAt = createdAt,
	)
}

fun DryCoconutDto.toDryCoconut(): DryCoconut {
	return DryCoconut(
		cropId = id,
		isReadyToHarvest = isReadyToHarvest == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		images = images ?: emptyList(),
		variety = dryCoconutVariety,
		isHarvested = isHarvested == true,
		isOnTree = isOnTree == true,
		isVerified = isVerified == true,
		isWithHusk = isWithHusk == true,
		isWithSemiHusk = isWithSemiHusk == true,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = 0,
		nextHarvestDate = nextHarvestDate,
		price = price,
		cropType = CropTypes.DRY_COCONUT,
		score = score ?: 0,
		isPremium = isPremium == true,
		measure = measure,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinate(),
		createdAt = createdAt,
	)
}

fun BananaDto.toBanana(): Banana {
	return Banana(
		cropId = id,
		isReadyToHarvest = isReadyToHarvest == true,
		variety = bananaVariety,
		cutCount = cutCount,
		cutType = cutType,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		isVerified = isVerified == true,
		numberOfTrees = numberOfTrees,
		numberOfTreesRTH = numberOfTreesRTH,
		nextHarvestDate = nextHarvestDate,
		tarShape = tarShape,
		tarWeight = tarWeight,
		price = price,
		cropType = CropTypes.BANANA,
		score = score ?: 0,
		isPremium = isPremium == true,
		measure = measure,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinate(),
		createdAt = createdAt,
		images = images ?: emptyList(),
	)
}

fun TurmericDto.toTurmeric(): Turmeric {
	fun getPolishType(): String{
		return if (isUnpolished == true) "Unpolished"
		else if (isSinglePolished == true) "Single Polished"
		else if (isDoublePolished == true) "Double Polished"
		else if (isRaw == true) "Raw"
		else ""
	}

	fun getTurmericType(): String? {
		return if (isRegular == true) "Regular"
		else if (isIPM == true) "IPM"
		else if (isOrganic == true) "Organic"
		else null
	}

	return Turmeric(
		cropId = id,
		variety = turmericVariety,
		isReadyToHarvest = isReadyToHarvest == true,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images ?: emptyList(),
		polishType = getPolishType(),
		turmericType = getTurmericType(),
		region = region,
		isVerified = isVerified == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		nextHarvestDate = nextHarvestDate,
		price = price,
		cropType = CropTypes.TURMERIC,
		score = score ?: 0,
		isPremium = isPremium == true,
		measure = measure,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinate(),
		createdAt = createdAt,
	)
}

fun MaizeDto.toMaize(): Maize {
	return Maize(
        cropId = id,
        images = images ?: emptyList(),
        isReadyToHarvest = isReadyToHarvest == true,
        isVerified = isVerified == true,
        variety = maizeVariety,
        price = price,
        isPremium = isPremium == true,
        cropType = CropTypes.MAIZE,
        score = score ?: 0,
        measure = measure,
        quantity = quantity,
        cropCoordinates = cropCoordinates?.toCoordinate(),
        createdAt = createdAt,
        willYouDryIt = willYouDryIt,
        otherVarietySelected = otherVarietySelected == true,
        otherVarietyName = otherVarietyName,
        nextHarvestDate = nextHarvestDate,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        lastHarvestDate = lastHarvestDate,
        isImageVarified = isImageVarified,
        acresExpected = acresExpected,
        updatedAt = updatedAt,
        moisturePercent = moisturePercent,
    )
}

fun SunflowerDto.toSunflower(): Sunflower {
	return Sunflower (
		cropId = id,
		images = images ?: emptyList(),
		isReadyToHarvest = isReadyToHarvest == true,
		isVerified = isVerified == true,
		variety = sunflowerVariety,
		price = price,
		isPremium = isPremium == true,
		cropType = CropTypes.SUNFLOWER,
		score = score ?: 0,
		measure = measure,
		quantity = quantity,
		cropCoordinates = cropCoordinates?.toCoordinate(),
		createdAt = createdAt,
	)
}

fun CoordinatesDto.toCoordinate(): Coordinates {
	return Coordinates(
		latitude = coordinates[0],
		longitude = coordinates[1]
	)
}