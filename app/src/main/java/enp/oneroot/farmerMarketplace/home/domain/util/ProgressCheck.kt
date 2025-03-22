package enp.oneroot.farmerMarketplace.home.domain.util

import android.util.Log


object ProgressCheck{
	fun countNullProperties(data: Any): Int {
		val properties = data::class.java.declaredFields
		return properties.count {
			it.isAccessible = true // Access private properties
			it.get(data) == null
		}
	}
	
	fun countTotalProperties(data: Any): Int {
		return data::class.java.declaredFields.size
	}
	
	fun calculateProgress(data: Any): Float {
		val totalProperties = countTotalProperties(data)
		val nullProperties = countNullProperties(data)
		Log.d("progress", "total: $totalProperties, null: $nullProperties")
		return (totalProperties - nullProperties) / totalProperties.toFloat()
	}
}