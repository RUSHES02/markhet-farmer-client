package enp.oneroot.farmerMarketplace.core.data.networking

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject

// Function to parse JSON values dynamically
fun parseJsonElement(element: JsonElement?): Any? {
	return when (element) {
		is JsonPrimitive -> {
			val content = element.contentOrNull
			when {
				content == null -> null // Handle "null" values gracefully
				element.isString -> content // Return as string
				content.toIntOrNull() != null -> content.toInt() // Convert to Int
				content.toDoubleOrNull() != null -> content.toDouble() // Convert to Double
				content.lowercase() == "true" || content.lowercase() == "false" -> content.toBoolean() // Convert to Boolean
				else -> content
			}
		}
		is JsonObject -> element.jsonObject.mapValues { parseJsonElement(it.value) }
		is JsonArray -> element.jsonArray.map { parseJsonElement(it) }
		else -> null // Return null safely instead of throwing an exception
	}
}
