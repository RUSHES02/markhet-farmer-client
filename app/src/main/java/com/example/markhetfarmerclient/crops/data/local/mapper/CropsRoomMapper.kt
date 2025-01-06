package com.example.markhetfarmerclient.crops.data.local.mapper

import com.example.markhetfarmerclient.crops.data.local.entity.BananaEntity
import com.example.markhetfarmerclient.crops.data.local.entity.DryCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.entity.TenderCoconutEntity
import com.example.markhetfarmerclient.crops.data.local.entity.TurmericEntity
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric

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
	)
}

fun DryCoconut.toDryCoconutEntity(): DryCoconutEntity {
	return DryCoconutEntity(
		cropId = cropId,
		name = "Dry Coconut",
		farmId = "TODO()",
		isReadyToHarvest = isReadyToHarvest,
		variety = variety,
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
		nextHarvestDate = nextHarvestDate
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
		tarWeight = tarWeight
	)
}

