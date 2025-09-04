package enp.oneroot.farmerMarketplace.core.presentation.utils

import android.util.Log
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes

class CropHelper {
	companion object {
		private val displayCropNameMap = mapOf(
			CropTypes.TENDER_COCONUT to mapOf(
				"en" to "Tender Coconut",
				"kn" to "ಎಳನೀರು",
				"hi" to "नारियल पानी",
				"ta" to "இளநீர்",
				"te" to "కొబ్బరి బోండాం"
			),
			CropTypes.DRY_COCONUT to mapOf(
				"en" to "Dry Coconut",
				"kn" to "ಒಣ ತೆಂಗಿನಕಾಯಿ",
				"hi" to "सूखा नारियल",
				"ta" to "உலர் தேங்காய்",
				"te" to "టెంకాయ"
			),
			CropTypes.TURMERIC to mapOf(
				"en" to "Turmeric",
				"kn" to "ಅರಿಶಿನ",
				"hi" to "हल्दी",
				"ta" to "மஞ்சள்",
				"te" to "పసుపు"
			),
			CropTypes.BANANA to mapOf(
				"en" to "Banana",
				"kn" to "ಬಾಳೆಹಣ್ಣು",
				"hi" to "केला",
				"ta" to "வாழைப்பழம்",
				"te" to "అరటి"
			),
			CropTypes.SUNFLOWER to mapOf(
				"en" to "Sunflower",
				"kn" to "ಸೂರ್ಯಕಾಂತಿ",
				"hi" to "सूरजमुखी",
				"ta" to "சூரியகாந்தி",
				"te" to "పొద్దుతిరుగుడు"
			),
			CropTypes.MAIZE to mapOf(
				"en" to "Maize",
				"kn" to "ಜೋಳ",
				"hi" to "मक्का",
				"ta" to "சோளம்",
				"te" to "మొక్కజొన్న"
			),
		)
		val extraCropsMap = mapOf(
			"en" to listOf("Rice", "Sweet Lemon", "Acranut", "Papaya", "Chilli", "Ragi", "Tomato", "Ginger"),
			"kn" to listOf("ಅಕ್ಕಿ", "ಮೋಸಂಬಿ ", "ಅಡಿಕೆ", "ಪಪ್ಪಾಯ", "ಮೆಣಸಿನಕಾಯಿ", "ರಾಗಿ", "ಟೊಮ್ಯಾಟೋ", "ಶುಂಠಿ"),
			"hi" to listOf("धान", "मौसंबी", "सुपारी", "पपीता", "मिर्च", "रागी", "टमाटर", "अदरक"),
			"ta" to listOf("நெல்", "இனிப்பு எலுமிச்சை", "அரேக்கனட்", "பப்பாளி", "மிளகாய்", "ராகி", "தக்காளி", "இஞ்சி")
		)
		
		
		fun getCropsPic(cropType: CropTypes): Int {
			Log.d("TAG", "getCropType: $cropType")
			return when (cropType) {
				CropTypes.TENDER_COCONUT -> R.drawable.ic_ten_coconut
				CropTypes.DRY_COCONUT -> R.drawable.ic_dry_coconut
				CropTypes.TURMERIC -> R.drawable.ic_turmeric
				CropTypes.BANANA -> R.drawable.ic_banana
				CropTypes.SUNFLOWER -> R.drawable.ic_sunflower
				CropTypes.MAIZE -> R.drawable.ic_corn
				else -> R.drawable.ic_add
			}
		}
		
		fun getOtherCropPic(cropName: String): Int {
			return when (cropName) {
				"Rice" -> R.drawable.ic_rice
				"Corn" -> R.drawable.ic_corn
				"Sweet Lemon" -> R.drawable.ic_sweetlime
				"Acranut" -> R.drawable.ic_acranut
				"Papaya" -> R.drawable.ic_papaya
				"Chilli" -> R.drawable.ic_chilli
				"Ragi" -> R.drawable.ic_ragi
				"Tomato" -> R.drawable.ic_tomato
				"Ginger" -> R.drawable.ic_ginger
				else -> R.drawable.ic_ten_coconut
			}
		}
		
		fun getCropType(cropName: String): CropTypes {
			return when (cropName.uppercase()) {
				"TENDER COCONUT" -> CropTypes.TENDER_COCONUT
				"DRY COCONUT" -> CropTypes.DRY_COCONUT
				"TURMERIC" -> CropTypes.TURMERIC
				"BANANA" -> CropTypes.BANANA
				"TENDER_COCONUT" -> CropTypes.TENDER_COCONUT
				"DRY_COCONUT" -> CropTypes.DRY_COCONUT
				"SUNFLOWER" -> CropTypes.SUNFLOWER
				"MAIZE" -> CropTypes.MAIZE
				else -> CropTypes.TENDER_COCONUT
			}
		}
		
		fun getCropType(cropName: String, language: String): CropTypes? {
			return displayCropNameMap.entries.firstOrNull { (_, names) ->
				names[language]?.equals(cropName, ignoreCase = true) == true
			}?.key
		}
		
		
		fun getCropName(cropType: CropTypes): String {
			return when (cropType) {
				CropTypes.TENDER_COCONUT -> "Tender Coconut"
				CropTypes.DRY_COCONUT -> "Dry Coconut"
				CropTypes.TURMERIC -> "Turmeric"
				CropTypes.BANANA -> "Banana"
				CropTypes.SUNFLOWER -> "Sunflower"
				CropTypes.MAIZE -> "Maize"
			}
		}
		
		fun getCropName(cropType: CropTypes, language: String): String {
			return displayCropNameMap[cropType]?.get(language)!!
		}
		
		fun getExtraCropTranslate(word: String, langTag: String): String {
			val enList = extraCropsMap["en"]
			val wordIndex = enList!!.indexOfFirst { it.equals(word, ignoreCase = true) }
			Log.d("CropHelper", "ExtraCrops: $enList")
			return extraCropsMap[langTag]!!.getOrNull(wordIndex)!!
//			return "rice"
		}
	}
}