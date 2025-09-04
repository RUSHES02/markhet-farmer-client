package enp.oneroot.farmerMarketplace.core.data.networking

import enp.oneroot.farmerMarketplace.crops.data.remote.dto.BananaDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.CropDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.DryCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.MaizeDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.SunflowerDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TenderCoconutDto
import enp.oneroot.farmerMarketplace.crops.data.remote.dto.TurmericDto
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlin.collections.contains

val cropJson: Json by lazy {
	Json {
		serializersModule = SerializersModule {
			polymorphic(CropDto::class) {
				subclass(TenderCoconutDto::class, TenderCoconutDto.serializer())
				subclass(DryCoconutDto::class, DryCoconutDto.serializer())
				subclass(TurmericDto::class, TurmericDto.serializer())
				subclass(BananaDto::class, BananaDto.serializer())
				subclass(MaizeDto::class, MaizeDto.serializer())
				subclass(SunflowerDto::class, SunflowerDto.serializer())
			}
		}
		ignoreUnknownKeys = true
	}
}

object CropDtoSerializer : KSerializer<CropDto> {
	override val descriptor: SerialDescriptor = buildClassSerialDescriptor("CropDto")
	
	override fun deserialize(decoder: Decoder): CropDto {
		require(decoder is JsonDecoder) // Ensure we are using a JsonDecoder
		val jsonElement = decoder.decodeJsonElement().jsonObject
		
		return when {
			"bananaVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(BananaDto.serializer(), jsonElement)
			}
			"tenderCoconutVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(TenderCoconutDto.serializer(), jsonElement)
			}
			"dryCoconutVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(DryCoconutDto.serializer(), jsonElement)
			}
			"turmericVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(TurmericDto.serializer(), jsonElement)
			}
			"maizeVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(MaizeDto.serializer(), jsonElement)
			}
			"sunflowerVariety" in jsonElement -> {
				decoder.json.decodeFromJsonElement(SunflowerDto.serializer(), jsonElement)
			}
			else -> {
				throw SerializationException("Unknown crop type")
			}
		}
	}
	
	override fun serialize(encoder: Encoder, value: CropDto) {
		require(encoder is JsonEncoder)
		val jsonElement = when (value) {
			is BananaDto -> encoder.json.encodeToJsonElement(BananaDto.serializer(), value)
			is TenderCoconutDto -> encoder.json.encodeToJsonElement(TenderCoconutDto.serializer(), value)
			is DryCoconutDto -> encoder.json.encodeToJsonElement(DryCoconutDto.serializer(), value)
			is TurmericDto -> encoder.json.encodeToJsonElement(TurmericDto.serializer(), value)
			is MaizeDto -> encoder.json.encodeToJsonElement(MaizeDto.serializer(), value)
			is SunflowerDto -> encoder.json.encodeToJsonElement(SunflowerDto.serializer(), value)
			else -> throw SerializationException("Unknown CropDto type for serialization")
		}
		encoder.encodeJsonElement(jsonElement)
	}
}