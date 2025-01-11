package com.example.markhetfarmerclient.crops.data.util

inline fun <reified T : Any> toNonNullMap(dataClass: T): Map<String, Any> {
	return T::class.members
		.asSequence() // Use a sequence for better performance with filtering and mapping
		.filterIsInstance<kotlin.reflect.KProperty1<T, *>>() // Ensure only properties are considered
		.filter { it.get(dataClass) != null } // Filter out properties with null values
		.associate { it.name to it.get(dataClass)!! } // Map property names to their non-null values
}