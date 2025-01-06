package com.example.markhetfarmerclient.crops.data.util

inline fun <reified T : Any> toNonNullMap(dataClass: T): Map<String, Any> {
	return T::class.members
		.filterIsInstance<kotlin.reflect.KProperty1<T, *>>()
		.filter { it.get(dataClass) != null }
		.associate { it.name to it.get(dataClass)!! }
}