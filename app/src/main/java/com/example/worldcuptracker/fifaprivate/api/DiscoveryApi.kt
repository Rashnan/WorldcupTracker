package com.example.worldcuptracker.fifaprivate.api

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class LiveMatchesResponse(
    @SerialName("Results") val results: List<CalendarMatchResponse>
)

@Serializable
data class CalendarMatchesResponse(
    @SerialName("Results") val results: List<CalendarMatchResponse>
)
