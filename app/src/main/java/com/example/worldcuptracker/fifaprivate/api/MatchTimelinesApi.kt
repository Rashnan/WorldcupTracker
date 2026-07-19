package com.example.worldcuptracker.fifaprivate.api

import coil3.decode.Decoder
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonElement

enum class MatchEventType(val code: Int, val label: String) {
    GOAL(0, "Goal"),
    YELLOW_CARD(2, "Yellow Card"),
    SUBSTITUTION(5, "Substitution"),
    PENALTY_AWARDED(6, "Penalty Awarded"),
    START_TIME(7, "Start Time"),
    END_TIME(8, "End Time"),
    ATTEMPT_AT_GOAL(12, "Attempt at Goal"),
    OFFSIDE(15, "Offside"),
    CORNER(16, "Corner"),
    FOUL(18, "Foul"),
    MATCH_END(26, "Match End"),
    PENALTY_GOAL(41, "Penalty Goal"),
    GOAL_PREVENTION(57, "Goal Prevention"),
    RESUME(78, "Resume"),
    COIN_TOSS(79, "Coin Toss"),
    DELAY(83, "Delay"),
    UNKNOWN(-1, "Unknown Event");

    companion object {
        fun fromInt(code: Int?): MatchEventType {
            return entries.find { it.code == code } ?: UNKNOWN
        }
    }
}

enum class MatchPeriod(val code: Int, val label: String) {
    COIN_TOSS(2, "Pre-match / Coin Toss"),
    FIRST_HALF(3, "First Half"),
    HALF_TIME(4, "Half-time Interval"),
    SECOND_HALF(5, "Second Half"),
    POST_MATCH(10, "Post-match / Full Time"),
    UNKNOWN(-1, "Unknown Period");

    companion object {
        fun fromInt(code: Int): MatchPeriod {
            return entries.find { it.code == code } ?: UNKNOWN
        }
    }
}

@Serializable
data class MatchTimelineResponse(
    @SerialName("IdStage") val idStage: String? = null,
    @SerialName("IdMatch") val idMatch: String? = null,
    @SerialName("IdCompetition") val idCompetition: String? = null,
    @SerialName("IdSeason") val idSeason: String? = null,
    @SerialName("IdGroup") val idGroup: String? = null,
    @SerialName("Event") val events: List<TimelineEvent>? = null,
    @SerialName("Properties") val properties: Map<String, JsonElement>? = null,
    @SerialName("IsUpdateable") val isUpdateable: Boolean? = null
)

@Serializable
data class TimelineEvent(
    @SerialName("EventId") val eventId: String? = null,
    @SerialName("IdTeam") val idTeam: String? = null,
    @SerialName("IdPlayer") val idPlayer: String? = null,
    @SerialName("Timestamp") val timestamp: String? = null,
    @SerialName("MatchMinute") val matchMinute: String? = null,
    @SerialName("Period") val period: Int? = null,
    @SerialName("HomeGoals") val homeGoals: Int? = null,
    @SerialName("AwayGoals") val awayGoals: Int? = null,
    @SerialName("Type") val type: Int? = null,
    @SerialName("Qualifiers") val qualifiers: List<JsonElement>? = null,
    @SerialName("TypeLocalized") val typeLocalized: List<LocalizedText>? = null,
    @SerialName("PositionX") val positionX: Double? = null,
    @SerialName("PositionY") val positionY: Double? = null,
    @SerialName("GoalGatePositionX") val goalGatePositionX: Double? = null,
    @SerialName("GoalGatePositionY") val goalGatePositionY: Double? = null,
    @SerialName("HomePenaltyGoals") val homePenaltyGoals: Int? = null,
    @SerialName("AwayPenaltyGoals") val awayPenaltyGoals: Int? = null,
    @SerialName("EventDescription") val eventDescription: List<LocalizedText>? = null
)