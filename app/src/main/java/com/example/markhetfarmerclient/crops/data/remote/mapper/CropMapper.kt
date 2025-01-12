package com.example.markhetfarmerclient.crops.data.remote.mapper

import com.example.markhetfarmerclient.crops.data.remote.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.TurmericDto
import com.example.markhetfarmerclient.crops.domain.modal.Banana
import com.example.markhetfarmerclient.crops.domain.modal.DryCoconut
import com.example.markhetfarmerclient.crops.domain.modal.TenderCoconut
import com.example.markhetfarmerclient.crops.domain.modal.Turmeric

fun TenderCoconutDto.toTenderCoconut(): TenderCoconut{
	return TenderCoconut(
		cropId = id!!,
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		heightOfTree = heightOfTree,
		images = images,
		isReadyToHarvest = isReadyToHarvest == true,
		isCropVerified = isVerified == true,
		lastHarvestDate = lastHarvestDate,
		nextHarvestDate = nextHarvestDate,
		numberOfNuts = numberOfNuts,
		numberOfTrees = numberOfTrees,
		nutsFromLastHarvest = nutsFromLastHarvest,
		variety = tenderCoconutVariety,
		price = price,
		hasSpots = hasSpots
	)
}

fun DryCoconutDto.toDryCoconut(): DryCoconut {
	return DryCoconut(
		cropId = id!!,
		isReadyToHarvest = isHarvested == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		images = images,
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
	)
}

fun BananaDto.toBanana(): Banana {
	return Banana(
		cropId = id!!,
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
		cropId = id!!,
		variety = turmericVariety,
		isReadyToHarvest = isHarvested == true,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images,
		polishType = getPolishType(),
		turmericType = getTurmericType(),
		region = region,
		isVerified = isVerified == true,
		generalHarvestCycleInDays = generalHarvestCycleInDays ?: 0,
		nextHarvestDate = nextHarvestDate,
		price = price,
	)
}
