package com.example.markhetfarmerclient.core.data.local

import android.content.Context
import androidx.core.content.edit
import com.example.markhetfarmerclient.home.domain.modal.Coordinates

class FarmerCoordinateManager(
	private val context: Context
) {
	
	private val TAG = "FarmerCoordinate"
	private val sharedPreferences = context.getSharedPreferences(
		FARMER_COORD_MANAGER, Context.MODE_PRIVATE
	)
	
	fun getCoordinates(): Coordinates {
		val latitude = sharedPreferences.getString(LATITUDE, null)
		val longitude = sharedPreferences.getString(LONGITUDE, null)
		return Coordinates(
			latitude = latitude!!.toDouble(),
			longitude = longitude!!.toDouble()
		)
	}
	
	suspend fun saveCoordinates(
		latitude: Double,
		longitude: Double,
	) {
		sharedPreferences.edit {
			putString(LATITUDE, latitude.toString())
			putString(LONGITUDE, longitude.toString())
		}
	}
	
	fun clearCoordinates() {
		sharedPreferences.edit {
			remove(LATITUDE)
			remove(LONGITUDE    )
		}
	}
	
	companion object {
		const val FARMER_COORD_MANAGER = "farmer_coordinate_manager"
		const val LATITUDE = "latitude"
		const val LONGITUDE = "longitude"
	}
}