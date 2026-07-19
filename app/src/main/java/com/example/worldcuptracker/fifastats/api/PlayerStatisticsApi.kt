package com.example.worldcuptracker.fifastats.api

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.descriptors.element
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.double
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonPrimitive

@Serializable(with = TeamStatSerializer::class)
data class PlayerStat(
    val name: String,
    val value: Double,
    val isActive: Boolean,
)

object PlayerStatSerializer: KSerializer<TeamStat> {
    override val descriptor: SerialDescriptor = buildClassSerialDescriptor("PlayerStat") {
        element<String>("name")
        element<Double>("value")
        element<Boolean>("isActive")
    }

    override fun serialize(encoder: Encoder, value: TeamStat) {
        TODO("You will not be serializing this so dont bother.")
    }

    override fun deserialize(decoder: Decoder): TeamStat {
        val input = decoder as JsonDecoder
        val array = input.decodeJsonElement().jsonArray

        if (array.size < 3) {
            throw SerializationException("Invalid player stat entry. Expected 3 elements but found: ${array.size}")
        }

        val name = array[0].jsonPrimitive.content
        val value = array[1].jsonPrimitive.double
        val isActive = array[2].jsonPrimitive.boolean

        return TeamStat(name, value, isActive)
    }
}

typealias MatchPlayerStatsResponse = Map<String, List<TeamStat>>
