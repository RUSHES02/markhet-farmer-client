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
		cropId = id,
		ageOfTree = ageOfTree,
		chutePercentage = chutePercentage,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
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
	)
}

fun DryCoconutDto.toDryCoconut(): DryCoconut {
	return DryCoconut(
		cropId = id,
		isReadyToHarvest = isHarvested,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		images = images,
		isHarvested = isHarvested == true,
		isOnTree = isOnTree == true,
		isVerified = isVerified == true,
		isWithHusk = isWithHusk == true,
		isWithSemiHusk = isWithSemiHusk == true,
		numberOfNutsAvailable = numberOfNutsAvailable,
		numberOfTrees = 0,
		nextHarvestDate = this@DryCoconutDto.nextHarvestDate,
	)
}

fun BananaDto.toBanana(): Banana {
	return Banana(
		cropId = id,
		isReadyToHarvest = isReadyToHarvest,
		variety = bananaVariety,
		cutCount = cutCount,
		cutType = cutType,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		isVerified = isVerified,
		numberOfTrees = numberOfTrees,
		numberOfTreesRTH = numberOfTreesRTH,
		nextHarvestDate = this@BananaDto.nextHarvestDate,
		tarShape = tarShape,
		tarWeight = tarWeight,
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
	
	fun getTurmericType(): String{
		return if (isRegular == true) "Regular"
		else if (isIPM == true) "IPM"
		else if (isOrganic == true) "Organic"
		else ""
	}
	
	return Turmeric(
		cropId = id,
		variety = turmericVariety,
		isReadyToHarvest = isHarvested,
		bulbQuantity = bulbQuantity,
		fingerQuantity = fingerQuantity,
		totalQuantity = totalQuantity,
		images = images,
		polishType = getPolishType(),
		turmericType = getTurmericType(),
		region = region,
		isVerified = isVerified,
		generalHarvestCycleInDays = generalHarvestCycleInDays,
		nextHarvestDate = this@TurmericDto.nextHarvestDate,
	)
}
