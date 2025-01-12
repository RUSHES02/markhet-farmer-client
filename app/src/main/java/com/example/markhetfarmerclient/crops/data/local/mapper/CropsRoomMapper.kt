package com.example.markhetfarmerclient.crops.data.local.mapper

import com.example.markhetfarmerclient.core.presentation.utils.getCropType
import com.example.markhetfarmerclient.crops.data.local.entity.BananaEntity
import com.example.markhetfarmerclient.crops.data.local.entity.CropEntity
import com.example.markhetfarmerclient.crops.data.local.entity.DryCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.entity.TenderCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.entity.TurmericEntity
import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.Crop
import com.example.markhetfarmerclient.crops.domain.modal.SuperCrop
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric

fun CropEntity.toCrops(): Crop {
	return Crop(
		cropId = cropId,
		cropType = getCropType(name),
		farmId = farmId,
		isReadyToHarvest = isReadyToHarvest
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
		isCropVerified = isCropVerified,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		hasSpots = hasSpots,
		price = price,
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
		isCropVerified = isCropVerified,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		hasSpots = hasSpots,
		price = price,
	)
}

fun DryCoconut.toDryCoconutEntity(): DryCoconutEntity {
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
		variety = variety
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
		variety = variety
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
		price = price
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
		price = price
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
		price = price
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
		images = images,
		isCropVerified = isVerified == true,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		hasSpots = hasSpots,
		price = price,
	)
}

fun DryCoconutDto.toDryCoconutEntity(): DryCoconutEntity {
	return DryCoconutEntity(
		cropId = id!!,
		name = "Dry Coconut",
		farmId = "TODO()",
		isReadyToHarvest = isReadyToHarvest == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		images = images,
		isHarvested = isHarvested == true,
		isOnTree = isOnTree == true,
		isVerified = isVerified == true,
		isWithHusk = isWithHusk == true,
		isWithSemiHusk = isWithSemiHusk == true,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = numberOfTrees,
		nextHarvestDate = nextHarvestDate,
		price = price,
		variety = dryCoconutVariety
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
		images = images,
		polishType = getPolishType(),
		turmericType = getTurmericType(),
		region = region,
		isVerified = isVerified == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		nextHarvestDate = nextHarvestDate,
		price = price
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