package enp.oneroot.farmerMarketplace.core.data.local

import android.content.Context
import androidx.core.content.edit

class LastSessionManager(
	private val context: Context
) {
	
	private val sharedPreferences = context.getSharedPreferences(
		LAST_SESSION_MANAGER, Context.MODE_PRIVATE
	)
	
	fun getLastSession(): String? = sharedPreferences.getString(LAST_SESSION, null).apply {
	}
	
	suspend fun saveLastSession(
		lastSession: String,
	) {
		sharedPreferences.edit {
			putString(LAST_SESSION, lastSession.toString())
		}
	}
	
	fun clearLastSession() {
		sharedPreferences.edit {
			remove(LAST_SESSION)
		}
	}
	
	companion object {
		const val LAST_SESSION_MANAGER = "lat_session_manager"
		const val LAST_SESSION = "crop_type"
	}
}