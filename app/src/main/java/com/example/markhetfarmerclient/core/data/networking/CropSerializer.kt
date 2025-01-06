package com.example.markhetfarmerclient.core.data.networking

import com.example.markhetfarmerclient.crops.data.remote.dto.dto.BananaDto
import com.example.markhetfarmerclient.crops.data.remote.dto.dto.CropDto
import com.example.markhetfarmerclient.crops.data.remote.dto.dto.DryCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.dto.TenderCoconutDto
import com.example.markhetfarmerclient.crops.data.remote.dto.dto.TurmericDto
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

val cropJson: Json by lazy {
	Json {
		serializersModule = SerializersModule {
			polymorphic(CropDto::class) {
				subclass(TenderCoconutDto::class, TenderCoconutDto.serializer())
				subclass(DryCoconutDto::class, DryCoconutDto.serializer())
				subclass(TurmericDto::class, TurmericDto.serializer())
				subclass(BananaDto::class, BananaDto.serializer())
			}
		}
		classDiscriminator = "cropName"
		ignoreUnknownKeys = true
	}
}

