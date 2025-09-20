package enp.oneroot.farmerMarketplace.crops.data.local.mapper

import android.util.Log
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import enp.oneroot.farmerMarketplace.core.presentation.utils.CropHelper.Companion.getCropType
import enp.oneroot.farmerMarketplace.crops.data.local.entity.BananaEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.CropEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.DryCoconutEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.MaizeEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.SunflowerEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.TenderCoconutEntity
import enp.oneroot.farmerMarketplace.crops.data.local.entity.TurmericEntity
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.MaizeDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.SunflowerDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import enp.oneroot.farmerMarketplace.crops.domain.modal.Banana
import enp.oneroot.farmerMarketplace.crops.domain.modal.Crop
import enp.oneroot.farmerMarketplace.crops.domain.modal.DryCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Maize
import enp.oneroot.farmerMarketplace.crops.domain.modal.Sunflower
import enp.oneroot.farmerMarketplace.crops.domain.modal.TenderCoconut
import enp.oneroot.farmerMarketplace.crops.domain.modal.Turmeric
import enp.oneroot.farmerMarketplace.home.domain.modal.Coordinates

fun CropEntity.toCrops(): Crop {
	Log.d("CropEntityMapper", "dryCoconut: ${this.name} || $isReadyToHarvest")
	return Crop(
		cropId = cropId,
		cropType = getCropType(name),
		farmId = farmId,
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		score = score,
		distance = distance,
		isVerified = isVerified,
		isPremium = isPremium,
		measure = measure,
		price = price,
		quantity = quantity,
		cropCoordinates = Coordinates(
			latitude = latitude ?: 0.0,
			longitude = longitude ?: 0.0
		),
		createdAt = createdAt,
		images = images,
	)
}

fun TenderCoconut.toTenderCoconutEntity(): TenderCoconutEntity {
	return TenderCoconutEntity(
		cropId = cropId,
		name = "Tender Coconut",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		heightOfTree = heightOfTree,
		images = images,
		isCropVerified = isVerified,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		hasSpots = hasSpots,
		price = price,
		score = score,
		distance = distance,
		isVerified = isVerified,
		isPremium = isPremium ?: false,
		measure = measure,
		quantity = quantity,
		latitude = cropCoordinates?.latitude,
		longitude = cropCoordinates?.longitude,
		createdAt = createdAt,
	)
}

fun TenderCoconutEntity.toTenderCoconut(): TenderCoconut {
	return TenderCoconut(
		cropId = cropId,
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		heightOfTree = heightOfTree,
		images = images,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		hasSpots = hasSpots,
		price = price,
		cropType = CropTypes.TENDER_COCONUT,
		score = score,
		distance = distance,
		isVerified = isVerified,
		isPremium = isPremium,
		measure = measure,
		quantity = quantity,
		cropCoordinates = Coordinates(
			latitude = latitude ?: 0.0,
			longitude = longitude ?: 0.0
		),
		createdAt = createdAt,
	)
}

fun TenderCoconutDto.toTenderCoconutEntity(): TenderCoconutEntity {
	return TenderCoconutEntity(
		cropId = id!!,
		name = "Tender Coconut",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest == true,
		variety = tenderCoconutVariety,
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		heightOfTree = heightOfTree,
		images = images ?: emptyList(),
		isCropVerified = isVerified == true,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		hasSpots = hasSpots,
		price = price,
		score = score ?:0,
		isVerified = isVerified == true,
		isPremium = isPremium == true,
		measure = measure,
		quantity = quantity,
		longitude = cropCoordinates?.coordinates[0],
		latitude = cropCoordinates?.coordinates[1],
		createdAt = createdAt,
	)
}

fun DryCoconut.toDryCoconutEntity(): DryCoconutEntity {
	Log.d("DryCoconutEntityMapper", "dryCoconut: $isReadyToHarvest")
	return DryCoconutEntity(
		cropId = cropId,
		name = "Dry Coconut",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		images = images,
		isHarvested = isHarvested,
		isOnTree = isOnTree,
		isVerified = isVerified,
		isWithHusk = isWithHusk,
		isWithSemiHusk = isWithSemiHusk,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = numberOfTrees,
		nextHarvestDate = nextHarvestDate,
		price = price,
		variety = variety,
		score = score,
		distance = distance,
		isPremium = isPremium ?: false,
		measure = measure,
		quantity = quantity,
		latitude = cropCoordinates?.latitude,
		longitude = cropCoordinates?.longitude,
		createdAt = createdAt,
	)
}

fun DryCoconutEntity.toDryCoconut(): DryCoconut {
	return DryCoconut(
		cropId = cropId,
		isReadyToHarvest = isReadyToHarvest,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		images = images,
		isHarvested = isHarvested,
		isOnTree = isOnTree,
		isVerified = isVerified,
		isWithHusk = isWithHusk,
		isWithSemiHusk = isWithSemiHusk,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = numberOfTrees,
		nextHarvestDate = nextHarvestDate,
		price = price,
		variety = variety,
		cropType = CropTypes.DRY_COCONUT,
		score = score,
		distance = distance,
		isPremium = isPremium,
		measure = measure,
		quantity = quantity,
		cropCoordinates = Coordinates(
			latitude = latitude ?: 0.0,
			longitude = longitude ?: 0.0
		),
		createdAt = createdAt,
	)
}

fun DryCoconutDto.toDryCoconutEntity(): DryCoconutEntity {
	return DryCoconutEntity(
		cropId = id!!,
		name = "Dry Coconut",
		farmId = "TODO()",
		isReadyToHarvest = isReadyToHarvest == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		images = images ?: emptyList(),
		isHarvested = isHarvested == true,
		isOnTree = isOnTree == true,
		isVerified = isVerified == true,
		isWithHusk = isWithHusk == true,
		isWithSemiHusk = isWithSemiHusk == true,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = numberOfTrees,
		nextHarvestDate = nextHarvestDate,
		price = price,
		variety = dryCoconutVariety,
		score = score ?:0,
		isPremium = isPremium == true,
		measure = measure,
		quantity = quantity,
		longitude = cropCoordinates?.coordinates[0],
		latitude = cropCoordinates?.coordinates[1],
		createdAt = createdAt,
	)
}


fun Turmeric.toTurmericEntity(): TurmericEntity {
	return TurmericEntity(
		cropId = cropId,
		name = "Turmeric",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images,
		polishType = polishType,
		turmericType = turmericType,
		region = region,
		isVerified = isVerified,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		nextHarvestDate = nextHarvestDate,
		price = price,
		score = score,
		distance = distance,
		isPremium = isPremium ?: false,
		measure = measure,
		quantity = quantity,
		latitude = cropCoordinates?.latitude,
		longitude = cropCoordinates?.longitude,
		createdAt = createdAt,
	)
}

fun TurmericEntity.toTurmeric(): Turmeric {
	return Turmeric(
		cropId = cropId,
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images,
		polishType = polishType,
		turmericType = turmericType,
		region = region,
		isVerified = isVerified,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		nextHarvestDate = nextHarvestDate,
		price = price,
		cropType = CropTypes.TURMERIC,
		score = score,
		distance = distance,
		isPremium = isPremium,
		measure = measure,
		quantity = quantity,
		cropCoordinates = Coordinates(
			latitude = latitude ?: 0.0,
			longitude = longitude ?: 0.0
		),
		createdAt = createdAt,
	)
}

fun TurmericDto.toTurmericEntity(): TurmericEntity {
	fun getPolishType(): String{
		return if (isUnpolished == true) "Unpolished"
		else if (isSinglePolished == true) "Single Polished"
		else if (isDoublePolished == true) "Double Polished"
		else if (isRaw == true) "Raw"
		else ""
	}

	fun getTurmericType(): String{
		return if (isRegular == true) "Regular"
		else if (isIPM == true) "IPM"
		else if (isOrganic == true) "Organic"
		else ""
	}

	return TurmericEntity(
		cropId = id!!,
		name = "Turmeric",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest == true,
		variety = turmericVariety,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images ?: emptyList(),
		polishType = getPolishType(),
		turmericType = getTurmericType(),
		region = region,
		isVerified = isVerified == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		nextHarvestDate = nextHarvestDate,
		longitude = cropCoordinates?.coordinates[0],
		latitude = cropCoordinates?.coordinates[1],
		price = price
	)
}

fun Banana.toBananaEntity(): BananaEntity {
	return BananaEntity(
		cropId = cropId,
		name = "Banana",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		cutCount = cutCount,
		cutType = cutType,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		isVerified = isVerified,
		numberOfTrees = numberOfTrees,
		numberOfTreesRTH = numberOfTreesRTH,
		nextHarvestDate = nextHarvestDate,
		tarShape = tarShape,
		tarWeight = tarWeight,
		price = price,
		score = score,
		distance = distance,
		isPremium = isPremium ?: false,
		measure = measure,
		quantity = quantity,
		latitude = cropCoordinates?.latitude,
		longitude = cropCoordinates?.longitude,
		createdAt = createdAt,
		images = images,
	)
}

fun BananaEntity.toBanana(): Banana {
	return Banana(
		cropId = cropId,
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		cutCount = cutCount,
		cutType = cutType,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		isVerified = isVerified,
		numberOfTrees = numberOfTrees,
		numberOfTreesRTH = numberOfTreesRTH,
		nextHarvestDate = nextHarvestDate,
		tarShape = tarShape,
		tarWeight = tarWeight,
		price = price,
		cropType = CropTypes.BANANA,
		score = score,
		distance = distance,
		isPremium = isPremium,
		measure = measure,
		quantity = quantity,
		cropCoordinates = Coordinates(
			latitude = latitude ?: 0.0,
			longitude = longitude ?: 0.0
		),
		createdAt = createdAt,
		images = images,
	)
}

fun BananaDto.toBananaEntity(): BananaEntity {
	return BananaEntity(
		cropId = id!!,
		name = "Banana",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest == true,
		variety = bananaVariety,
		cutCount = cutCount,
		cutType = cutType,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		isVerified = isVerified == true,
		numberOfTrees = numberOfTrees,
		numberOfTreesRTH = numberOfTreesRTH,
		nextHarvestDate = nextHarvestDate,
		tarShape = tarShape,
		tarWeight = tarWeight,
		price = price
	)
}

fun Maize.toMazeEntity(): MaizeEntity {
	return MaizeEntity(
        cropId = cropId,
        name = "Maize",
        farmId = "",
        isReadyToHarvest = isReadyToHarvest,
        variety = variety,
        images = images,
        price = price,
        score = score,
        distance = distance,
        isVerified = isVerified,
        isPremium = isPremium ?: false,
        measure = measure,
        quantity = quantity,
        latitude = cropCoordinates?.latitude,
        longitude = cropCoordinates?.longitude,
        createdAt = createdAt,
        nextHarvestDate = nextHarvestDate,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        lastHarvestDate = lastHarvestDate,
        isImageVarified = isImageVarified,
        willYouDryIt = willYouDryIt,
        acresExpected = acresExpected,
        updatedAt = updatedAt,
        moisturePercent = moisturePercent,
    )
}

fun MaizeEntity.toMaze(): Maize {
	return Maize(
        cropId = cropId,
        isReadyToHarvest = isReadyToHarvest,
        variety = variety,
        images = images,
        price = price,
        cropType = CropTypes.MAIZE,
        score = score,
        distance = distance,
        isVerified = isVerified,
        isPremium = isPremium,
        measure = measure,
        quantity = quantity,
        cropCoordinates = Coordinates(
            latitude = latitude ?: 0.0,
            longitude = longitude ?: 0.0
        ),
        createdAt = createdAt,
        nextHarvestDate = nextHarvestDate,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
        lastHarvestDate = lastHarvestDate,
        isImageVarified = isImageVarified,
        willYouDryIt = willYouDryIt,
        acresExpected = acresExpected,
        updatedAt = updatedAt,
        moisturePercent = moisturePercent,
    )
}

fun MaizeDto.toMazeEntity(): MaizeEntity {
	return MaizeEntity(
        cropId = id!!,
        name = "Maize",
        farmId = "",
        isReadyToHarvest = isReadyToHarvest == true,
        variety = maizeVariety,
        images = images ?: emptyList(),
        price = price,
        score = score ?: 0,
        isVerified = isVerified == true,
        isPremium = isPremium == true,
        measure = measure,
        quantity = quantity,
        createdAt = createdAt,
        longitude = cropCoordinates?.coordinates[0],
        latitude = cropCoordinates?.coordinates[1],
		nextHarvestDate = nextHarvestDate,
        generalHarvestCycleInDays = generalHarvestCycleInDays,
		lastHarvestDate = lastHarvestDate,
		isImageVarified = isImageVarified == true,
		willYouDryIt = willYouDryIt == true,
		acresExpected = acresExpected,
		updatedAt = updatedAt,
        moisturePercent = moisturePercent
    )
}

fun Sunflower.toSunflowerEntity(): SunflowerEntity {
	return SunflowerEntity(
		cropId = cropId,
		name = "Sunflower",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		images = images,
		price = price,
		score = score,
		distance = distance,
		isVerified = isVerified,
		isPremium = isPremium ?: false,
		measure = measure,
		quantity = quantity,
		latitude = cropCoordinates?.latitude,
		longitude = cropCoordinates?.longitude,
		createdAt = createdAt,
	)
}

fun SunflowerEntity.toSunflower(): Sunflower {
	return Sunflower(
		cropId = cropId,
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
		images = images,
		price = price,
		cropType = CropTypes.SUNFLOWER,
		score = score,
		distance = distance,
		isVerified = isVerified,
		isPremium = isPremium,
		measure = measure,
		quantity = quantity,
		cropCoordinates = Coordinates(
			latitude = latitude ?: 0.0,
			longitude = longitude ?: 0.0
		),
		createdAt = createdAt,
	)
}

fun SunflowerDto.toSunflowerEntity(): SunflowerEntity {
	return SunflowerEntity(
		cropId = id!!,
		name = "Sunflower",
		farmId = "",
		isReadyToHarvest = isReadyToHarvest == true,
		variety = sunflowerVariety,
		images = images ?: emptyList(),
		price = price,
		score = score ?: 0,
		isVerified = isVerified == true,
		isPremium = isPremium == true,
		measure = measure,
		quantity = quantity,
		createdAt = createdAt,
		longitude = cropCoordinates?.coordinates[0],
		latitude = cropCoordinates?.coordinates[1],
	)
}