package enp.oneroot.farmerMarketplace.core.presentation.utils

import android.util.Log
import enp.oneroot.farmerMarketplace.R
import enp.oneroot.farmerMarketplace.core.domain.CropTypes
import kotlin.collections.get
import kotlin.text.get
class CropHelper {
	companion object {
		private val displayCropNameMap = mapOf(
			CropTypes.TENDER_COCONUT to mapOf(
				"en" to "Tender Coconut",
				"kn" to "ಎಳನೀರು",
				"hi" to "नारियल पानी",
				"ta" to "மென்மையான தேங்காய்"
			),
			CropTypes.DRY_COCONUT to mapOf(
				"en" to "Dry Coconut",
				"kn" to "ಒಣ ತೆಂಗಿನಕಾಯಿ",
				"hi" to "सूखा नारियल",
				"ta" to "உலர்ந்த தேங்காய்"
			),
			CropTypes.TURMERIC to mapOf(
				"en" to "Turmeric",
				"kn" to "ಅರಿಶಿನ",
				"hi" to "हल्दी",
				"ta" to "மஞ்சள்"
			),
			CropTypes.BANANA to mapOf(
				"en" to "Banana",
				"kn" to "ಬಾಳೆಹಣ್ಣು",
				"hi" to "केला",
				"ta" to "செய்"
			)
		)
		val extraCropsMap = mapOf(
			"en" to listOf("Rice", "Corn", "Sweet Lemon", "Acranut", "Papaya", "Chilli", "Ragi", "Tomato", "Ginger"),
			"kn" to listOf("ಅಕ್ಕಿ", "ಜೋಳ", "ಮೋಸಂಬಿ ", "ಅಡಿಕೆ", "ಪಪ್ಪಾಯ", "ಮೆಣಸಿನಕಾಯಿ", "ರಾಗಿ", "ಟೊಮ್ಯಾಟೋ", "ಶುಂಠಿ"),
			"hi" to listOf("धान", "मकई", "मौसंबी", "सुपारी", "पपीता", "मिर्च", "रागी", "टमाटर", "अदरक"),
			"ta" to listOf("நெல்", "சோளம்", "இனிப்பு எலுமிச்சை", "அரேக்கனட்", "பப்பாளி", "மிளகாய்", "ராகி", "தக்காளி", "இஞ்சி")
		)
		
		
		fun getCropsPic(cropType: CropTypes): Int {
			Log.d("TAG", "getCropType: $cropType")
			return when (cropType) {
				CropTypes.TENDER_COCONUT -> R.drawable.ic_ten_coconut
				CropTypes.DRY_COCONUT -> R.drawable.ic_dry_coconut
				CropTypes.TURMERIC -> R.drawable.ic_turmeric
				CropTypes.BANANA -> R.drawable.ic_banana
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